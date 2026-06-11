package com.realestate.mapper;

import com.realestate.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);

    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(String username);

    @Insert("INSERT INTO user (username, password, nickname, phone, email, avatar, role, status, login_fail_count, lock_time, create_time, update_time) " +
            "VALUES (#{username}, #{password}, #{nickname}, #{phone}, #{email}, #{avatar}, #{role}, #{status}, #{loginFailCount}, #{lockTime}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE user SET nickname = #{nickname}, phone = #{phone}, email = #{email}, avatar = #{avatar}, update_time = NOW() WHERE id = #{id}")
    int update(User user);

    @Update("UPDATE user SET password = #{password}, update_time = NOW() WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("password") String password);

    @Update("UPDATE user SET status = #{status}, update_time = NOW() WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    @Update("UPDATE user SET login_fail_count = #{loginFailCount}, lock_time = #{lockTime}, update_time = NOW() WHERE id = #{id}")
    int updateLoginFailInfo(User user);

    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);

    @Select("SELECT * FROM user WHERE username LIKE CONCAT('%', #{username}, '%') " +
            "AND (#{role} IS NULL OR role = #{role}) " +
            "AND (#{status} IS NULL OR status = #{status}) " +
            "ORDER BY create_time DESC")
    List<User> selectList(@Param("username") String username, @Param("role") Integer role, @Param("status") Integer status);

    @Select("SELECT COUNT(*) FROM user WHERE username LIKE CONCAT('%', #{username}, '%') " +
            "AND (#{role} IS NULL OR role = #{role}) " +
            "AND (#{status} IS NULL OR status = #{status})")
    Long selectCount(@Param("username") String username, @Param("role") Integer role, @Param("status") Integer status);

    @Select("SELECT COUNT(*) FROM user")
    Long countTotal();

    @Select("SELECT COUNT(*) FROM user WHERE DATE(create_time) = CURDATE()")
    Long countTodayNew();
}
