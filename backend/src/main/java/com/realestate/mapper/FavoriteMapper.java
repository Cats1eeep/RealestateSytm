package com.realestate.mapper;

import com.realestate.entity.Favorite;
import com.realestate.vo.FavoriteVO;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FavoriteMapper {

    @Select("SELECT * FROM favorite WHERE id = #{id}")
    Favorite selectById(Long id);

    @Select("SELECT * FROM favorite WHERE user_id = #{userId} AND house_id = #{houseId}")
    Favorite selectByUserAndHouse(@Param("userId") Long userId, @Param("houseId") Long houseId);

    @Insert("INSERT INTO favorite (user_id, house_id, create_time) VALUES (#{userId}, #{houseId}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Favorite favorite);

    @Delete("DELETE FROM favorite WHERE user_id = #{userId} AND house_id = #{houseId}")
    int deleteByUserAndHouse(@Param("userId") Long userId, @Param("houseId") Long houseId);

    @Select("SELECT f.id, f.house_id, h.title, h.community, h.region, h.house_type, " +
            "h.area, h.total_price, h.cover_image, f.create_time " +
            "FROM favorite f INNER JOIN house h ON f.house_id = h.id " +
            "WHERE f.user_id = #{userId} ORDER BY f.create_time DESC")
    List<FavoriteVO> selectListByUserId(@Param("userId") Long userId);

    @Select("SELECT COUNT(*) FROM favorite WHERE user_id = #{userId}")
    Long countByUserId(Long userId);

    @Select("SELECT COUNT(*) FROM favorite")
    Long countTotal();

    @Select("SELECT COUNT(*) FROM favorite WHERE user_id = #{userId} AND house_id = #{houseId}")
    int checkFavoriteExists(@Param("userId") Long userId, @Param("houseId") Long houseId);
}
