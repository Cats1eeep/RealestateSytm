package com.realestate.service;

import com.realestate.dto.*;
import com.realestate.entity.User;
import com.realestate.vo.LoginVO;
import com.realestate.vo.PageResultVO;
import com.realestate.vo.UserVO;

public interface UserService {
    UserVO register(UserRegisterDTO registerDTO);
    LoginVO login(UserLoginDTO loginDTO);
    void logout();
    UserVO getCurrentUserInfo();
    void updateUserInfo(UserUpdateDTO updateDTO);
    void updatePassword(PasswordUpdateDTO passwordDTO);
    PageResultVO<UserVO> getUserList(String username, Integer role, Integer status, Integer page, Integer size);
    void updateUserStatus(UserStatusUpdateDTO statusDTO);
    void deleteUser(Long userId);
    User getUserById(Long id);
}
