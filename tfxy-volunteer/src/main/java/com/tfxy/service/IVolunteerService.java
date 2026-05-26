package com.tfxy.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.dto.VolunteerFromDTO;
import com.tfxy.entity.Volunteer;
import com.tfxy.query.ExportPageQuery;
import com.tfxy.query.OrderAndUserQuery;
import com.tfxy.query.VolunteerQuery;
import com.tfxy.result.PageResult;
import com.tfxy.vo.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface IVolunteerService extends IService<Volunteer> {

    void addVolunteer(VolunteerFromDTO volunteerDTO);


    PageResult<VolunteerVO> adminPageVolunteer(VolunteerQuery query);

    void alterVolunteerStatus(Long volunteerId, Integer status);

    VolunteerVO queryDetailsById(Long volunteerId);

    VolunteerVO queryEditByIdAndType(Long id);

    void editVolunteer(VolunteerFromDTO volunteerDTO);

    PageResult<OrderAndUserVO> queryPageOrderAndStudent(OrderAndUserQuery pageDTO);

    Integer getVolunteerValueById(Long userId);

    PageResult<VolunteerVO> getVolunteerByAdminId(VolunteerQuery query);

    List<BusinessDataVO2> queryAllOrderById(List<Long> volunteerIds);

    List<BusinessDataVO> queryAllVolunteerByTime(LocalDateTime todayStart, LocalDateTime todayEnd);

    Double sumByMap(Map map);

    Integer countByMap(Map map);

    PageResult<UserAndVolunteerVO> getVolunteerByUserId(VolunteerQuery query);

    List<Long> queryVolunteerTitle(String volunteerTitle);

    List<BusinessDataVO> getVolunteerInfoList(Set<Long> vIds);

    PageResult<BusinessDataVO> exportPage(ExportPageQuery exportPageQuery);
}
