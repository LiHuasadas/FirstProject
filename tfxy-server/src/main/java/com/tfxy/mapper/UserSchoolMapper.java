package com.tfxy.mapper;

import com.tfxy.annotation.AutoFill;
import com.tfxy.entity.UserSchool;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-11
 */
public interface UserSchoolMapper extends BaseMapper<UserSchool> {

    @AutoFill(OperationType.INSERT)
    @Insert("INSERT INTO user_school(id_number, school_id, create_time, update_time, create_user, update_user) " +
            "VALUES(#{idNumber}, #{schoolId}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void joinSchoolClass(UserSchool userSchool);

}
