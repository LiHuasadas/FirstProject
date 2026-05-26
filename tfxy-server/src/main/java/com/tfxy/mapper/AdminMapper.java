package com.tfxy.mapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 管理员信息 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
public interface AdminMapper extends BaseMapper<Admin> {

    @Insert("INSERT INTO admin (" +
            "admin_images,name, username, password, phone, sex, id_number, status, " +
            "create_time, update_time, create_user, update_user" +") VALUES (" +
            "#{adminImages},#{name}, #{username}, #{password}, #{phone}, #{sex}, #{idNumber}, #{status}, " +
            "#{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void register(Admin admin);
}
