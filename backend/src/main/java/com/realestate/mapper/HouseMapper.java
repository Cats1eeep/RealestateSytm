package com.realestate.mapper;

import com.realestate.entity.House;
import org.apache.ibatis.annotations.*;
import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface HouseMapper {

    @Select("SELECT * FROM house WHERE id = #{id}")
    House selectById(Long id);

    @Insert("INSERT INTO house (title, community, region, address, house_type, area, total_price, unit_price, " +
            "floor, total_floor, orientation, decoration, description, cover_image, status, audit_status, " +
            "create_user_id, create_time, update_time) " +
            "VALUES (#{title}, #{community}, #{region}, #{address}, #{houseType}, #{area}, #{totalPrice}, #{unitPrice}, " +
            "#{floor}, #{totalFloor}, #{orientation}, #{decoration}, #{description}, #{coverImage}, #{status}, #{auditStatus}, " +
            "#{createUserId}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(House house);

    @Update("UPDATE house SET title = #{title}, community = #{community}, region = #{region}, " +
            "address = #{address}, house_type = #{houseType}, area = #{area}, total_price = #{totalPrice}, " +
            "unit_price = #{unitPrice}, floor = #{floor}, total_floor = #{totalFloor}, " +
            "orientation = #{orientation}, decoration = #{decoration}, description = #{description}, " +
            "cover_image = #{coverImage}, status = #{status}, update_time = NOW() WHERE id = #{id}")
    int update(House house);

    @Delete("DELETE FROM house WHERE id = #{id}")
    int deleteById(Long id);

    @Update("UPDATE house SET audit_status = #{auditStatus}, update_time = NOW() WHERE id = #{id}")
    int updateAuditStatus(@Param("id") Long id, @Param("auditStatus") Integer auditStatus);

    @Select("SELECT * FROM house WHERE status = 1 AND audit_status = 1 " +
            "AND (#{region} IS NULL OR region = #{region}) " +
            "AND (#{houseType} IS NULL OR house_type = #{houseType}) " +
            "AND (#{minPrice} IS NULL OR total_price >= #{minPrice}) " +
            "AND (#{maxPrice} IS NULL OR total_price <= #{maxPrice}) " +
            "AND (#{minArea} IS NULL OR area >= #{minArea}) " +
            "AND (#{maxArea} IS NULL OR area <= #{maxArea}) " +
            "ORDER BY create_time DESC")
    List<House> selectList(@Param("region") String region, @Param("houseType") String houseType,
                           @Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice,
                           @Param("minArea") BigDecimal minArea, @Param("maxArea") BigDecimal maxArea);

    @Select("SELECT * FROM house WHERE (title LIKE CONCAT('%', #{keyword}, '%') " +
            "OR community LIKE CONCAT('%', #{keyword}, '%') " +
            "OR address LIKE CONCAT('%', #{keyword}, '%')) " +
            "AND status = 1 AND audit_status = 1 ORDER BY create_time DESC")
    List<House> searchByKeyword(@Param("keyword") String keyword);

    @Select("SELECT * FROM house WHERE title LIKE CONCAT('%', #{title}, '%') " +
            "AND (#{status} IS NULL OR status = #{status}) " +
            "AND (#{auditStatus} IS NULL OR audit_status = #{auditStatus}) " +
            "ORDER BY create_time DESC")
    List<House> selectAdminList(@Param("title") String title, @Param("status") Integer status, @Param("auditStatus") Integer auditStatus);

    @Select("SELECT COUNT(*) FROM house")
    Long countTotal();

    @Select("SELECT COUNT(*) FROM house WHERE DATE(create_time) = CURDATE()")
    Long countTodayNew();

    @Select("SELECT COUNT(*) FROM house WHERE audit_status = 0")
    Long countPendingAudit();
}
