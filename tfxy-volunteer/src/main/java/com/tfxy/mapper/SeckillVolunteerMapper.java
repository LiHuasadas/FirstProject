package com.tfxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.SeckillVolunteer;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 秒杀义工表，与义工是一对一关系 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface SeckillVolunteerMapper extends BaseMapper<SeckillVolunteer> {

    @AutoFill(OperationType.INSERT)
    @Insert("insert into seckill_volunteer(volunteer_id,stock,begin_time,end_time,create_time,update_time,create_user,update_user) " +
            "values(#{volunteerId},#{stock},#{beginTime},#{endTime},#{createTime},#{updateTime},#{createUser},#{updateUser})")
    void saveSeckillVolunteer(SeckillVolunteer seckillVolunteer);

    @AutoFill(OperationType.UPDATE)
    @Update("update seckill_volunteer set stock = #{stock},begin_time = #{beginTime},end_time = #{endTime}," +
            "update_time = #{updateTime},update_user = #{updateUser} where volunteer_id = #{volunteerId}")
    Integer editKillVolunteer(SeckillVolunteer seckillVolunteer);
}
