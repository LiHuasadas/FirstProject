package com.tfxy.tools;


import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.ReservationService;

import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.VolunteerVO;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Component
public class ReservationTool {

    private final ReservationService reservationService;

//    @Tool("义工分页查询")
//    public Result<PageResult<VolunteerVO>> pageReservation(
//            @P(value = "查询的义工名称",required = false) String title,
//            @P(value ="义工活动开始时间 格式为yyyy-MM-dd'T'HH:mm",required = false) String rulesBegintime,
//            @P(value ="义工活动结束时间 格式为yyyy-MM-dd'T'HH:mm",required = false) String rulesEndtime,
//            @P(value ="义工服务时长",required = false) Integer volunteerValue,
//            @P(value ="义工类型(普通义工/热门义工)",required = false) String type,
//            @P(value ="义工状态(上架/下架/过期)",required = false) String status
//    ) {
//        return reservationService.volunteerPage(title, LocalDateTime.parse(rulesBegintime)
//                            ,LocalDateTime.parse(rulesEndtime),volunteerValue,type,status);
//    }

    @Tool("热门义工报名")
    public Result seckillReservation(
            @P("义工id") Integer id
    ){
        return reservationService.volunteerSeckill(id);
    }

    @Tool("日常义工报名")
    public Result generaVolunteer(
            @P("义工id") Integer id
    ){
        return reservationService.volunteerGenera(id);
    }

    @Tool("根据义工名称分页查询")
    public Result<PageResult<VolunteerVO>> pageReservation(
            @P(value = "查询的义工名称",required = false) String title
    ) {
        return reservationService.volunteerPage(title);
    }

    @Tool("查询个人详情")
    Result<UserAndSchoolVO> DetailsQueryStudentById(
            @P(value = "用户id") Long userId){
        return reservationService.DetailsQueryStudentById(userId);
    }

}
