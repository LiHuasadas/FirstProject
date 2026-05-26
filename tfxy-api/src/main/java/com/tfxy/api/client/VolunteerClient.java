package com.tfxy.api.client;
import com.tfxy.api.config.DefaultFeignConfig;
import com.tfxy.query.VolunteerQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.vo.VolunteerVO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "volunteer-service", configuration = DefaultFeignConfig.class)
public interface VolunteerClient {

//    @PostMapping("/volunteer/page")
//    @Operation(summary = "用户端查询已经发布的全部义工数据", description = "分页查询义工")
//    Result<PageResult<VolunteerVO>> pageVolunteer(@RequestBody VolunteerQuery query );
//


    @Operation(summary = "日常义工报名", description = "日常义工报名")
    @PostMapping("/order/genera/{id}")
    Result generaVolunteer(@PathVariable("id") Long volunteerId);


    @Operation(summary = "热门义工报名", description = "热门义工报名")
    @PostMapping("/volunteer/order/seckill/{id}")
    Result seckillVolunteer(@PathVariable("id") Long volunteerId);

    @PostMapping("/volunteer/page")
    @Operation(summary = "用户端端查询已经发布的全部义工数据", description = "分页查询义工")
    Result<PageResult<VolunteerVO>> pageVolunteer(String title);

}
