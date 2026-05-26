package com.tfxy.api.client;

import com.tfxy.api.config.DefaultFeignConfig;
import com.tfxy.entity.User;
import com.tfxy.result.Result;
import com.tfxy.vo.UserAndSchoolVO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;

@FeignClient(value = "user-service", configuration = DefaultFeignConfig.class)
public interface UserClient {

    @Operation(summary = "学生详情")
    @GetMapping("/user/queryStudentDetailsById/{userId}")
    Result<UserAndSchoolVO> queryStudentDetailsById(@PathVariable("userId") Long userId);

    @Operation(summary = "根据用户id查询用户学号")
    @GetMapping("/user/getIdNumberById/{userId}")
     Result<User> getIdNumberById(@PathVariable("userId") Long userId);

    @Operation(summary = "根据用户id批量查询用户信息")
    @GetMapping("/user/listByIds")
    Result<List<User>> listByIds(@RequestParam("userIds") Collection<Long> userIds);

}
