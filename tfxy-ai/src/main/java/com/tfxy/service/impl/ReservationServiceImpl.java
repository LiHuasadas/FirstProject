package com.tfxy.service.impl;

import com.tfxy.api.client.UserClient;
import com.tfxy.api.client.VolunteerClient;
import com.tfxy.enums.VolunteerStatus;
import com.tfxy.enums.VolunteerType;
import com.tfxy.query.VolunteerQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.ReservationService;
import com.tfxy.util.EnumConvertUtil;
import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.VolunteerVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;


@RequiredArgsConstructor
@Service
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    private final VolunteerClient volunteerClient;
    private final UserClient userClient;

//    @Override
//    public Result<PageResult<VolunteerVO>> volunteerPage(String title, LocalDateTime rulesBegintime, LocalDateTime rulesEndtime,
//                                                         Integer volunteerValue, String type, String status) {
//
////        Integer typeValue = EnumConvertUtil.getEnumValue(VolunteerType.class, type);
////        Integer statusValue = EnumConvertUtil.getEnumValue(VolunteerStatus.class, status);
//        VolunteerQuery query = VolunteerQuery.builder()
//                .title(title)
//                .rulesBegintime(rulesBegintime)
//                .rulesEndtime(rulesEndtime)
//                .volunteerValue(volunteerValue)
//                .build();
//        Result<PageResult<VolunteerVO>> page = volunteerClient.pageVolunteer(query);
//        return page;
//    }

    @Override
    public Result<PageResult<VolunteerVO>> volunteerPage(String title) {
        VolunteerQuery query = VolunteerQuery.builder()
                .title(title)
                .build();
        Result<PageResult<VolunteerVO>> page = volunteerClient.pageVolunteer(title);
        return page;
    }

    @Override
    public Result volunteerSeckill(Integer id) {
        return volunteerClient.seckillVolunteer(Long.valueOf(id));
    }

    @Override
    public Result<UserAndSchoolVO> DetailsQueryStudentById(Long userId) {
        return userClient.queryStudentDetailsById(userId);
    }

    @Override
    public Result volunteerGenera(Integer id) {
        return volunteerClient.generaVolunteer(Long.valueOf(id));
    }

}
