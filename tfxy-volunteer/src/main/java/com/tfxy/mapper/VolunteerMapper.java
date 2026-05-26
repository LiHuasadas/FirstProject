package com.tfxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tfxy.annotation.AutoFill;
import com.tfxy.entity.Volunteer;
import com.tfxy.enumeration.OperationType;
import com.tfxy.query.OrderAndUserQuery;
import com.tfxy.result.PageResult;
import com.tfxy.vo.BusinessDataVO2;
import com.tfxy.vo.OrderAndUserVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface VolunteerMapper extends BaseMapper<Volunteer> {

    /**
     * 新增义工
     * @param volunteer
     */
    @AutoFill(value = OperationType.INSERT)
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id") // 新增主键返回配置
    @Insert("insert into volunteer(title, volunteer_images, sub_title, rules," +
            " rules_beginTime, rules_endTime, volunteer_value, type, create_time, update_time, create_user, update_user) " +
            "values(#{title}, #{volunteerImages}, #{subTitle}, #{rules},#{rulesBegintime},#{rulesEndtime}, #{volunteerValue}, #{type}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void saveVolunteer(Volunteer volunteer);
    /**
     * 修改义工状态
     * @param volunteer
     */
    @AutoFill(value = OperationType.UPDATE)
    @Insert("update volunteer set status = #{status},update_time = #{updateTime},update_user = #{updateUser} where id = #{id}")
    void alterVolunteerStatus(Volunteer volunteer);
    /**
     * 修改义工
     * @param volunteer
     */
    @AutoFill(value = OperationType.UPDATE)
    void editVolunteer(Volunteer volunteer);


    Page<OrderAndUserVO> queryPageOrderAndStudent(Page<OrderAndUserVO> page, @Param("query") OrderAndUserQuery query);

    List<BusinessDataVO2> queryAllOrderById(@Param("volunteerIds") List<Long> volunteerIds);

    Double sumByMap(Map map);

    Integer countByMap(Map map);
}
