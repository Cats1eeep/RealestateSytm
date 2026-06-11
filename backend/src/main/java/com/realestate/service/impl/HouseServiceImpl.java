package com.realestate.service.impl;

import com.realestate.dto.HouseAuditDTO;
import com.realestate.dto.HouseQueryDTO;
import com.realestate.dto.HouseSaveDTO;
import com.realestate.entity.House;
import com.realestate.exception.BusinessException;
import com.realestate.mapper.FavoriteMapper;
import com.realestate.mapper.HouseMapper;
import com.realestate.service.HouseService;
import com.realestate.utils.UserContext;
import com.realestate.vo.HouseDetailVO;
import com.realestate.vo.HouseListVO;
import com.realestate.vo.PageResultVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HouseServiceImpl implements HouseService {

    private final HouseMapper houseMapper;
    private final FavoriteMapper favoriteMapper;

    public HouseServiceImpl(HouseMapper houseMapper, FavoriteMapper favoriteMapper) {
        this.houseMapper = houseMapper;
        this.favoriteMapper = favoriteMapper;
    }

    @Override
    public PageResultVO<HouseListVO> getHouseList(HouseQueryDTO queryDTO) {
        List<House> houses = houseMapper.selectList(
                queryDTO.getRegion(),
                queryDTO.getHouseType(),
                queryDTO.getMinPrice(),
                queryDTO.getMaxPrice(),
                queryDTO.getMinArea(),
                queryDTO.getMaxArea()
        );

        int page = queryDTO.getPage();
        int size = queryDTO.getSize();
        int offset = (page - 1) * size;

        List<HouseListVO> list = houses.stream()
                .skip(offset)
                .limit(size)
                .map(this::toListVO)
                .collect(Collectors.toList());

        PageResultVO<HouseListVO> result = new PageResultVO<>();
        result.setList(list);
        result.setTotal((long) houses.size());
        result.setPage(page);
        result.setSize(size);
        result.setPages((int) Math.ceil((double) houses.size() / size));
        return result;
    }

    @Override
    public HouseDetailVO getHouseDetail(Long id) {
        House house = houseMapper.selectById(id);
        if (house == null) {
            throw new BusinessException("房源不存在");
        }
        if (house.getStatus() != 1 || house.getAuditStatus() != 1) {
            throw new BusinessException("房源不可查看");
        }

        HouseDetailVO vo = new HouseDetailVO();
        BeanUtils.copyProperties(house, vo);

        Long userId = UserContext.getCurrentUserId();
        if (userId != null) {
            boolean isFavorited = favoriteMapper.checkFavoriteExists(userId, id) > 0;
            vo.setIsFavorited(isFavorited);
        } else {
            vo.setIsFavorited(false);
        }

        return vo;
    }

    @Override
    public PageResultVO<HouseListVO> searchHouses(String keyword, Integer page, Integer size) {
        List<House> houses = houseMapper.searchByKeyword(keyword);

        int offset = (page - 1) * size;
        List<HouseListVO> list = houses.stream()
                .skip(offset)
                .limit(size)
                .map(this::toListVO)
                .collect(Collectors.toList());

        PageResultVO<HouseListVO> result = new PageResultVO<>();
        result.setList(list);
        result.setTotal((long) houses.size());
        result.setPage(page);
        result.setSize(size);
        result.setPages((int) Math.ceil((double) houses.size() / size));
        return result;
    }

    @Override
    @Transactional
    public void createHouse(HouseSaveDTO saveDTO) {
        House house = new House();
        BeanUtils.copyProperties(saveDTO, house);

        // 计算单价 (总价 / 面积)
        if (house.getTotalPrice() != null && house.getArea() != null && house.getArea().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal unitPrice = house.getTotalPrice().divide(house.getArea(), 2, RoundingMode.HALF_UP);
            house.setUnitPrice(unitPrice);
        }

        house.setStatus(saveDTO.getStatus() != null ? saveDTO.getStatus() : 1);
        house.setAuditStatus(0); // 待审核
        house.setCreateUserId(UserContext.getCurrentUserId());

        houseMapper.insert(house);
    }

    @Override
    @Transactional
    public void updateHouse(HouseSaveDTO saveDTO) {
        if (saveDTO.getId() == null) {
            throw new BusinessException("房源ID不能为空");
        }

        House house = houseMapper.selectById(saveDTO.getId());
        if (house == null) {
            throw new BusinessException("房源不存在");
        }

        BeanUtils.copyProperties(saveDTO, house);

        // 重新计算单价
        if (house.getTotalPrice() != null && house.getArea() != null && house.getArea().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal unitPrice = house.getTotalPrice().divide(house.getArea(), 2, RoundingMode.HALF_UP);
            house.setUnitPrice(unitPrice);
        }

        houseMapper.update(house);
    }

    @Override
    @Transactional
    public void deleteHouse(Long id) {
        House house = houseMapper.selectById(id);
        if (house == null) {
            throw new BusinessException("房源不存在");
        }
        houseMapper.deleteById(id);
    }

    @Override
    public PageResultVO<HouseListVO> getAdminHouseList(String title, Integer status, Integer auditStatus, Integer page, Integer size) {
        List<House> houses = houseMapper.selectAdminList(
                title != null ? title : "",
                status,
                auditStatus
        );

        int offset = (page - 1) * size;
        List<HouseListVO> list = houses.stream()
                .skip(offset)
                .limit(size)
                .map(this::toListVO)
                .collect(Collectors.toList());

        PageResultVO<HouseListVO> result = new PageResultVO<>();
        result.setList(list);
        result.setTotal((long) houses.size());
        result.setPage(page);
        result.setSize(size);
        result.setPages((int) Math.ceil((double) houses.size() / size));
        return result;
    }

    @Override
    @Transactional
    public void auditHouse(HouseAuditDTO auditDTO) {
        House house = houseMapper.selectById(auditDTO.getHouseId());
        if (house == null) {
            throw new BusinessException("房源不存在");
        }
        houseMapper.updateAuditStatus(auditDTO.getHouseId(), auditDTO.getAuditStatus());
    }

    private HouseListVO toListVO(House house) {
        HouseListVO vo = new HouseListVO();
        BeanUtils.copyProperties(house, vo);
        return vo;
    }
}
