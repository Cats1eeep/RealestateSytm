package com.realestate.service.impl;

import com.realestate.entity.Favorite;
import com.realestate.entity.House;
import com.realestate.exception.BusinessException;
import com.realestate.mapper.FavoriteMapper;
import com.realestate.mapper.HouseMapper;
import com.realestate.service.FavoriteService;
import com.realestate.utils.UserContext;
import com.realestate.vo.FavoriteVO;
import com.realestate.vo.PageResultVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteMapper favoriteMapper;
    private final HouseMapper houseMapper;

    public FavoriteServiceImpl(FavoriteMapper favoriteMapper, HouseMapper houseMapper) {
        this.favoriteMapper = favoriteMapper;
        this.houseMapper = houseMapper;
    }

    @Override
    @Transactional
    public void addFavorite(Long houseId) {
        // 检查房源是否存在
        House house = houseMapper.selectById(houseId);
        if (house == null) {
            throw new BusinessException("房源不存在");
        }

        Long userId = UserContext.getCurrentUserId();
        if (userId == null) {
            throw new BusinessException("用户未登录");
        }

        // 检查是否已收藏
        if (favoriteMapper.checkFavoriteExists(userId, houseId) > 0) {
            throw new BusinessException("已收藏该房源");
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setHouseId(houseId);
        favoriteMapper.insert(favorite);
    }

    @Override
    @Transactional
    public void removeFavorite(Long houseId) {
        Long userId = UserContext.getCurrentUserId();
        if (userId == null) {
            throw new BusinessException("用户未登录");
        }

        favoriteMapper.deleteByUserAndHouse(userId, houseId);
    }

    @Override
    public PageResultVO<FavoriteVO> getFavoriteList(Integer page, Integer size) {
        Long userId = UserContext.getCurrentUserId();
        if (userId == null) {
            throw new BusinessException("用户未登录");
        }

        List<FavoriteVO> favorites = favoriteMapper.selectListByUserId(userId);
        Long total = favoriteMapper.countByUserId(userId);

        int offset = (page - 1) * size;
        List<FavoriteVO> list = favorites.stream()
                .skip(offset)
                .limit(size)
                .toList();

        PageResultVO<FavoriteVO> result = new PageResultVO<>();
        result.setList(list);
        result.setTotal(total);
        result.setPage(page);
        result.setSize(size);
        result.setPages((int) Math.ceil((double) total / size));
        return result;
    }

    @Override
    public boolean isFavorited(Long houseId) {
        Long userId = UserContext.getCurrentUserId();
        if (userId == null) {
            return false;
        }
        return favoriteMapper.checkFavoriteExists(userId, houseId) > 0;
    }
}
