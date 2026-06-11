package com.realestate.controller;

import com.realestate.dto.HouseQueryDTO;
import com.realestate.dto.HouseSaveDTO;
import com.realestate.service.HouseService;
import com.realestate.vo.HouseDetailVO;
import com.realestate.vo.HouseListVO;
import com.realestate.vo.PageResultVO;
import com.realestate.vo.ResultVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/house")
public class HouseController {

    private final HouseService houseService;

    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @GetMapping("/list")
    public ResultVO<PageResultVO<HouseListVO>> getHouseList(HouseQueryDTO queryDTO) {
        PageResultVO<HouseListVO> result = houseService.getHouseList(queryDTO);
        return ResultVO.success(result);
    }

    @GetMapping("/detail/{id}")
    public ResultVO<HouseDetailVO> getHouseDetail(@PathVariable Long id) {
        HouseDetailVO detailVO = houseService.getHouseDetail(id);
        return ResultVO.success(detailVO);
    }

    @GetMapping("/search")
    public ResultVO<PageResultVO<HouseListVO>> searchHouses(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        PageResultVO<HouseListVO> result = houseService.searchHouses(keyword, page, size);
        return ResultVO.success(result);
    }

    @PostMapping
    public ResultVO<Void> createHouse(@Valid @RequestBody HouseSaveDTO saveDTO) {
        houseService.createHouse(saveDTO);
        return ResultVO.success();
    }

    @PutMapping
    public ResultVO<Void> updateHouse(@Valid @RequestBody HouseSaveDTO saveDTO) {
        houseService.updateHouse(saveDTO);
        return ResultVO.success();
    }

    @DeleteMapping("/{id}")
    public ResultVO<Void> deleteHouse(@PathVariable Long id) {
        houseService.deleteHouse(id);
        return ResultVO.success();
    }
}
