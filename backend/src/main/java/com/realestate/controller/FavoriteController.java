package com.realestate.controller;

import com.realestate.service.FavoriteService;
import com.realestate.vo.FavoriteVO;
import com.realestate.vo.PageResultVO;
import com.realestate.vo.ResultVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favorite")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @PostMapping("/add")
    public ResultVO<Void> addFavorite(@RequestParam Long houseId) {
        favoriteService.addFavorite(houseId);
        return ResultVO.success();
    }

    @DeleteMapping("/remove/{houseId}")
    public ResultVO<Void> removeFavorite(@PathVariable Long houseId) {
        favoriteService.removeFavorite(houseId);
        return ResultVO.success();
    }

    @GetMapping("/list")
    public ResultVO<PageResultVO<FavoriteVO>> getFavoriteList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        PageResultVO<FavoriteVO> result = favoriteService.getFavoriteList(page, size);
        return ResultVO.success(result);
    }
}
