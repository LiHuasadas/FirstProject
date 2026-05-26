package com.tfxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.GeneralVolunteer;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 日常义工表（招募人数大于50），与义工是一对一关系 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface GeneralVolunteerMapper extends BaseMapper<GeneralVolunteer> {

    @AutoFill(OperationType.INSERT)
    @Insert("insert into general_volunteer(volunteer_id,stock,begin_time,end_time,create_time,update_time,create_user,update_user) " +
            "values(#{volunteerId},#{stock},#{beginTime},#{endTime},#{createTime},#{updateTime},#{createUser},#{updateUser})")
    void saveGeneralVolunteer(GeneralVolunteer generalVolunteer);

    @AutoFill(value = OperationType.UPDATE)
    @Update("update general_volunteer set stock = #{stock},begin_time = #{beginTime},end_time = #{endTime}," +
            "update_time = #{updateTime},update_user = #{updateUser} where volunteer_id = #{volunteerId}")
    void editGeneralVolunteer(GeneralVolunteer generalVolunteer);

    @Delete("delete from general_volunteer where volunteer_id = #{id}")
    void deleteGeneralVolunteer(Long id);
}
