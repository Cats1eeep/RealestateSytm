package com.realestate.controller;

import com.realestate.dto.PasswordUpdateDTO;
import com.realestate.dto.UserLoginDTO;
import com.realestate.dto.UserRegisterDTO;
import com.realestate.dto.UserUpdateDTO;
import com.realestate.service.UserService;
import com.realestate.vo.LoginVO;
import com.realestate.vo.ResultVO;
import com.realestate.vo.UserVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResultVO<UserVO> register(@Valid @RequestBody UserRegisterDTO registerDTO) {
        UserVO userVO = userService.register(registerDTO);
        return ResultVO.success(userVO);
    }

    @PostMapping("/login")
    public ResultVO<LoginVO> login(@Valid @RequestBody UserLoginDTO loginDTO) {
        LoginVO loginVO = userService.login(loginDTO);
        return ResultVO.success(loginVO);
    }

    @PostMapping("/logout")
    public ResultVO<Void> logout() {
        userService.logout();
        return ResultVO.success();
    }

    @GetMapping("/info")
    public ResultVO<UserVO> getUserInfo() {
        UserVO userVO = userService.getCurrentUserInfo();
        return ResultVO.success(userVO);
    }

    @PutMapping("/update")
    public ResultVO<Void> updateUserInfo(@Valid @RequestBody UserUpdateDTO updateDTO) {
        userService.updateUserInfo(updateDTO);
        return ResultVO.success();
    }

    @PutMapping("/password")
    public ResultVO<Void> updatePassword(@Valid @RequestBody PasswordUpdateDTO passwordDTO) {
        userService.updatePassword(passwordDTO);
        return ResultVO.success();
    }
}
