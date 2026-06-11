package com.realestate.service.impl;

import com.realestate.dto.*;
import com.realestate.entity.User;
import com.realestate.exception.BusinessException;
import com.realestate.mapper.UserMapper;
import com.realestate.service.UserService;
import com.realestate.utils.CaptchaUtil;
import com.realestate.utils.UserContext;
import com.realestate.vo.LoginVO;
import com.realestate.vo.PageResultVO;
import com.realestate.vo.UserVO;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final HttpSession session;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserMapper userMapper, HttpSession session) {
        this.userMapper = userMapper;
        this.session = session;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    @Transactional
    public UserVO register(UserRegisterDTO dto) {
        if (!CaptchaUtil.validate(session, dto.getCaptchaKey(), dto.getCaptcha())) {
            throw new BusinessException("验证码错误");
        }
        if (userMapper.selectByUsername(dto.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new BusinessException("两次输入的密码不一致");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        user.setRole(0);
        user.setStatus(1);
        user.setLoginFailCount(0);
        userMapper.insert(user);

        CaptchaUtil.remove(session, dto.getCaptchaKey());
        return toVO(user);
    }

    @Override
    public LoginVO login(UserLoginDTO dto) {
        if (!CaptchaUtil.validate(session, dto.getCaptchaKey(), dto.getCaptcha())) {
            throw new BusinessException("验证码错误");
        }

        User user = userMapper.selectByUsername(dto.getUsername());
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        if (user.getLockTime() != null && user.getLockTime().isAfter(LocalDateTime.now())) {
            throw new BusinessException("账号已被锁定");
        }
        boolean matches = passwordEncoder.matches(dto.getPassword(), user.getPassword());
        System.out.println("DEBUG: input password=" + dto.getPassword());
        System.out.println("DEBUG: stored hash=" + user.getPassword());
        System.out.println("DEBUG: matches=" + matches);
        System.out.println("DEBUG: new hash for input=" + passwordEncoder.encode(dto.getPassword()));
        if (!matches) {
            int failCount = user.getLoginFailCount() + 1;
            user.setLoginFailCount(failCount);
            if (failCount >= 5) {
                user.setLockTime(LocalDateTime.now().plusMinutes(30));
                userMapper.updateLoginFailInfo(user);
                throw new BusinessException("密码错误次数过多，账号已锁定30分钟");
            }
            userMapper.updateLoginFailInfo(user);
            throw new BusinessException("用户名或密码错误");
        }

        if (user.getLoginFailCount() > 0) {
            user.setLoginFailCount(0);
            user.setLockTime(null);
            userMapper.updateLoginFailInfo(user);
        }

        session.setAttribute("userId", user.getId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole());

        CaptchaUtil.remove(session, dto.getCaptchaKey());

        LoginVO vo = new LoginVO();
        BeanUtils.copyProperties(user, vo);
        return vo;
    }

    @Override
    public void logout() {
        session.invalidate();
    }

    @Override
    public UserVO getCurrentUserInfo() {
        Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return toVO(user);
    }

    @Override
    @Transactional
    public void updateUserInfo(UserUpdateDTO dto) {
        Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setNickname(dto.getNickname());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        user.setAvatar(dto.getAvatar());
        userMapper.update(user);
    }

    @Override
    @Transactional
    public void updatePassword(PasswordUpdateDTO dto) {
        Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (!encrypt(dto.getOldPassword()).equals(user.getPassword())) {
            throw new BusinessException("原密码错误");
        }
        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new BusinessException("两次输入的新密码不一致");
        }
        userMapper.updatePassword(userId, encrypt(dto.getNewPassword()));
    }

    @Override
    public PageResultVO<UserVO> getUserList(String username, Integer role, Integer status, Integer page, Integer size) {
        List<User> users = userMapper.selectList(username, role, status);
        Long total = userMapper.selectCount(username, role, status);

        int offset = (page - 1) * size;
        List<UserVO> list = users.stream()
                .skip(offset)
                .limit(size)
                .map(this::toVO)
                .collect(Collectors.toList());

        PageResultVO<UserVO> result = new PageResultVO<>();
        result.setList(list);
        result.setTotal(total);
        result.setPage(page);
        result.setSize(size);
        result.setPages((int) Math.ceil((double) total / size));
        return result;
    }

    @Override
    @Transactional
    public void updateUserStatus(UserStatusUpdateDTO dto) {
        User user = userMapper.selectById(dto.getUserId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        userMapper.updateStatus(dto.getUserId(), dto.getStatus());
    }

    @Override
    @Transactional
    public void deleteUser(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        userMapper.deleteById(userId);
    }

    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    private String encrypt(String password) {
        return passwordEncoder.encode(password);
    }


    private UserVO toVO(User user) {
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        return vo;
    }
}
