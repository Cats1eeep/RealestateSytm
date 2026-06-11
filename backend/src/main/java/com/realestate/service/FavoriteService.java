package com.realestate.service;

import com.realestate.vo.FavoriteVO;
import com.realestate.vo.PageResultVO;

public interface FavoriteService {
    void addFavorite(Long houseId);
    void removeFavorite(Long houseId);
    PageResultVO<FavoriteVO> getFavoriteList(Integer page, Integer size);
    boolean isFavorited(Long houseId);
}
