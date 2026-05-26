package com.tfxy.service;

import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.VolunteerVO;

import java.time.LocalDateTime;

public interface ReservationService{

    Result<PageResult<VolunteerVO>> volunteerPage(String title);

//    Result<PageResult<VolunteerVO>> volunteerPage(String title, LocalDateTime rulesBegintime,LocalDateTime rulesEndtime,
//                                                  Integer volunteerValue,String type,String status);

    Result volunteerSeckill(Integer id);

    Result<UserAndSchoolVO> DetailsQueryStudentById(Long userId);

    Result volunteerGenera(Integer id);
}
