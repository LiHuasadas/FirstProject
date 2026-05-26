package com.tfxy.api.client;

import com.tfxy.api.config.DefaultFeignConfig;
import com.tfxy.entity.Admin;
import com.tfxy.result.Result;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.UserAndSchoolVO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@FeignClient(value = "admin-service", configuration = DefaultFeignConfig.class)
public interface AdminClient {

    @Operation(summary = "查询管理员名称") //volunteer-service用到
    @GetMapping("/admin/getAdminNameById/{id}")
    Admin getAdminNameById(@PathVariable("id") Long id);

    @Operation(summary = "查询学校信息") //user-service用到
    @GetMapping("/school/getSchoolAndUser/{idNumber}")
    Result<UserAndSchoolVO> getSchoolAndUser(@PathVariable("idNumber") String idNumber);

    @Operation(summary = "根据名称查询管理员id")
    @GetMapping("/admin/getAdminId/{name}")
    List<Long> getAdminId(@PathVariable("name") String name);

    @Operation(summary = "批量查询管理员名称")
    @GetMapping("/admin/getBatchNameById/{ids}")
    Map<Long, String> getBatchNameById(@PathVariable("ids") Collection<Long> ids);
}
