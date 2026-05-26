package com.tfxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.entity.User;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;

/**
 * <p>
 * 用户信息 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface UserMapper extends BaseMapper<User> {

    @AutoFill(value = OperationType.INSERT)
    @Insert("insert into user(id_number,name,username,password,phone,sex,create_time,create_user) " +
            "values(#{idNumber},#{name},#{username},#{password},#{phone},#{sex},#{createTime},#{createUser})")
    void register(User user);

    @AutoFill(value = OperationType.UPDATE)
    @Insert("update user set status=#{status},update_time=#{updateTime},update_user=#{updateUser} where id=#{id}")
    void alterStudentStatus(User user);
}
