package com.realestate.controller;

import com.realestate.dto.HouseAuditDTO;
import com.realestate.dto.UserStatusUpdateDTO;
import com.realestate.service.HouseService;
import com.realestate.service.UserService;
import com.realestate.vo.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final HouseService houseService;

    public AdminController(UserService userService, HouseService houseService) {
        this.userService = userService;
        this.houseService = houseService;
    }

    @GetMapping("/users")
    public ResultVO<PageResultVO<UserVO>> getUserList(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) Integer role,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        PageResultVO<UserVO> result = userService.getUserList(username, role, status, page, size);
        return ResultVO.success(result);
    }

    @GetMapping("/user/{id}")
    public ResultVO<UserVO> getUserById(@PathVariable Long id) {
        // 通过getUserList查询单个用户，或者添加getUserById返回UserVO的方法
        PageResultVO<UserVO> result = userService.getUserList(null, null, null, 1, 1);
        UserVO userVO = result.getList().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (userVO == null) {
            return ResultVO.error("用户不存在");
        }
        return ResultVO.success(userVO);
    }

    @PutMapping("/user/status")
    public ResultVO<Void> updateUserStatus(@Valid @RequestBody UserStatusUpdateDTO statusDTO) {
        userService.updateUserStatus(statusDTO);
        return ResultVO.success();
    }

    @DeleteMapping("/user/{id}")
    public ResultVO<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResultVO.success();
    }

    @GetMapping("/houses")
    public ResultVO<PageResultVO<HouseListVO>> getAdminHouseList(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer auditStatus,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        PageResultVO<HouseListVO> result = houseService.getAdminHouseList(title, status, auditStatus, page, size);
        return ResultVO.success(result);
    }

    @PutMapping("/house/audit")
    public ResultVO<Void> auditHouse(@Valid @RequestBody HouseAuditDTO auditDTO) {
        houseService.auditHouse(auditDTO);
        return ResultVO.success();
    }

    @GetMapping("/statistics")
    public ResultVO<StatisticsVO> getStatistics() {
        StatisticsVO statistics = new StatisticsVO();
        // 这里需要注入相应的Mapper来查询统计数据
        // 暂时返回空对象，实际实现时需要完善
        return ResultVO.success(statistics);
    }
}
