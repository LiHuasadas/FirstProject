package com.tfxy.controller;
import com.tfxy.entity.VolunteerOrder;
import com.tfxy.result.Result;
import com.tfxy.service.IVolunteerOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@Tag(name = "义工报名相关接口", description = "义工报名curd操作等接口")
@RequiredArgsConstructor
@RestController
@RequestMapping("/volunteer")
public class VolunteerOrderController {

    private final IVolunteerOrderService volunteerOrderService;

    /**
     *用户端热门义工报名
     * @param volunteerId
     * @return
     */
    @Operation(summary = "热门义工报名", description = "热门义工报名")
    @PostMapping("/order/seckill/{id}")
    public Result seckillVolunteer(@PathVariable("id") Long volunteerId){
        return Result.success(volunteerOrderService.seckillVolunteer(volunteerId));
    }
    /**
     * 用户端日常义工报名
     * @param volunteerId
     * @return
     */
    @Operation(summary = "日常义工报名", description = "日常义工报名")
    @PostMapping("/order/genera/{id}")
    public Result generaVolunteer(@PathVariable("id") Long volunteerId){
        return Result.success(volunteerOrderService.generaVolunteer(volunteerId));
    }
    /**管理端
     * 批量 确认完成完成某个学生义工 + 核销义工 List<Long> id
     */
    @Operation(summary = "批量 确认或者取消义工 核销义工")
    @PutMapping("/{id}/{status}")
    public Result alterOrderStatus(@PathVariable("id") List<Long> id,
                                   @PathVariable("status") Integer status){
        volunteerOrderService.alterOrderStatus(id,status);
        return Result.success();
    }

    /**用户端
     * 根据orderId （用户只有取消权限）取消我的义工
     * @return
     */
    @PutMapping("alterMyVolunteerStatus/{orderId}/{status}")
    @Operation(summary = "取消参加我的义工", description =   "取消参加我的义工")
    public Result alterMyVolunteerStatus(@PathVariable("status") Integer status,
                                         @PathVariable("orderId") Long orderId){
        return Result.success(volunteerOrderService.alterMyVolunteerStatus(status,orderId));
    }


}
