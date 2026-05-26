package com.tfxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.entity.VolunteerOrder;
import com.tfxy.enumeration.OperationType;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface VolunteerOrderMapper extends BaseMapper<VolunteerOrder> {

    /**
     * 添加义工订单
     * @param volunteerOrder
     */
    @Insert("INSERT INTO volunteer_order (id, user_id, volunteer_id, create_time, update_time, create_user) " +
            "VALUES (#{id}, #{userId}, #{volunteerId}, #{createTime}, #{updateTime}, #{createUser})")
    @AutoFill(value = OperationType.INSERT)
    void saveOrder(VolunteerOrder volunteerOrder);

    /**
     * 修改义工订单状态
     */
    @AutoFill(value = OperationType.UPDATE)
    void alterOrderStatus(VolunteerOrder orders);

}
