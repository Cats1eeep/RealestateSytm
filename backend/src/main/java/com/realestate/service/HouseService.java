package com.realestate.service;

import com.realestate.dto.HouseAuditDTO;
import com.realestate.dto.HouseQueryDTO;
import com.realestate.dto.HouseSaveDTO;
import com.realestate.vo.HouseDetailVO;
import com.realestate.vo.HouseListVO;
import com.realestate.vo.PageResultVO;

public interface HouseService {
    PageResultVO<HouseListVO> getHouseList(HouseQueryDTO queryDTO);
    HouseDetailVO getHouseDetail(Long id);
    PageResultVO<HouseListVO> searchHouses(String keyword, Integer page, Integer size);
    void createHouse(HouseSaveDTO saveDTO);
    void updateHouse(HouseSaveDTO saveDTO);
    void deleteHouse(Long id);
    PageResultVO<HouseListVO> getAdminHouseList(String title, Integer status, Integer auditStatus, Integer page, Integer size);
    void auditHouse(HouseAuditDTO auditDTO);
}
