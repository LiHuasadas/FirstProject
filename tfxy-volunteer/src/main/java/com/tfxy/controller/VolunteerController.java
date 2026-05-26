package com.tfxy.controller;
import com.tfxy.dto.VolunteerFromDTO;
import com.tfxy.query.OrderAndUserQuery;
import com.tfxy.query.VolunteerQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.IVolunteerService;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.UserAndVolunteerVO;
import com.tfxy.vo.VolunteerVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/volunteer")
@Tag(name = "义工信息相关接口", description = "义工curd操作等接口")
public class VolunteerController {

    private final IVolunteerService volunteerService;

    /**管理端
     * 新增义工
     * @param volunteerDTO
     * @return
     *1.前端传回来的招募规则，格式如同这样 “时间11月17日（周一）到11月21日（周五）9:50-10:50，15:50-16:50”
     */
    @PostMapping("/add")
    @Operation(summary = "管理端新增义工", description = "新增义工")
    public void addVolunteer(@RequestBody VolunteerFromDTO volunteerDTO){
        volunteerService.addVolunteer(volunteerDTO);
    }
    /**用户端和管理端
     * 条件查询已经发布的全部义工数据，进行分页展示
     * @return
     */
    @PostMapping("/page")
    @Operation(summary = "查询已经发布的全部义工数据", description = "分页查询义工")
    public Result<PageResult<VolunteerVO>> pageVolunteer(VolunteerQuery query){
        log.info("义工分页查询，参数为：{}", query);
        return Result.success(volunteerService.adminPageVolunteer(query));
    }
    /**
     * 管理端 只能修改自己发布的义工信息
     * 根据id查询自己发布的义工信息
     * @return
     */
    @GetMapping("/getVolunteerByAdminId")
    @Operation(summary = "管理员查询自己发布的义工信息", description = "管理员查询自己发布的义工信息")
    public Result<PageResult<VolunteerVO>> getVolunteerByAdminId(VolunteerQuery query){
        return Result.success(volunteerService.getVolunteerByAdminId(query));
    }
    /**管理端
     * 义工取消上架和恢复上架
     * @param volunteerId
     * @param status
     * @return
     */
    @Operation(summary = "管理端义工取消上架和恢复上架", description = "义工取消上架和恢复上架")
    @PutMapping("/alterVolunteerStatus/{volunteerId}/{status}")
    public void alterVolunteerStatus(@PathVariable("volunteerId") Long volunteerId,
                                        @PathVariable("status") Integer status){
        log.info("义工取消上架和恢复上架，参数为：{}", volunteerId);
        volunteerService.alterVolunteerStatus(volunteerId,status);
    }
    /**管理端
     * 编辑义工功能 需要先回显数据
     */
    //1.回显当前义工数据，回显的数据要和新增的数据一致 管理端
    @Operation(summary = "义工回显数据", description = "义工回显数据")
    @GetMapping("/queryByIdAndType/{id}")
    public Result<VolunteerVO> queryEditByIdAndType(@PathVariable("id") Long id){
        log.info("编辑义工功能 回显数据，参数为：{}", id);
        return Result.success(volunteerService.queryEditByIdAndType(id));
    }
    //2.实现编辑功能 管理端
    @Operation(summary = "编辑义工功能", description = "编辑义工功能")
    @PutMapping("/edit")
    public Result editVolunteer(@RequestBody VolunteerFromDTO volunteerDTO){
        log.info("编辑义工功能，参数为：{}", volunteerDTO);
        volunteerService.editVolunteer(volunteerDTO);
        return Result.success();
    }
    /**用户端和管理端
     * 根据id查询义工详情
     * @param volunteerId
     * @return
     */
    @GetMapping("/queryDetailsById/{volunteerId}")
    @Operation(summary = "义工详情", description = "义工详情")
    public Result<VolunteerVO> queryDetailsById(@PathVariable("volunteerId") Long volunteerId){
        return Result.success(volunteerService.queryDetailsById(volunteerId));
    }
    /**管理端
     * 分页 义工信息 和 参加的学生信息
     * @param pageDTO
     * @return
     */
    @GetMapping("/queryPageByVolunteerId")
    @Operation(summary = "分页 义工信息 和 参加的学生信息", description = "分页 查询义工信息 和 参加的学生信息")
    public Result<PageResult<OrderAndUserVO>> queryPageOrderAndStudent(OrderAndUserQuery pageDTO){
        log.info("分页 义工信息 和 参加的学生信息，参数为：{}", pageDTO);
        return Result.success(volunteerService.queryPageOrderAndStudent(pageDTO));
    }
    /**
     * 用户端，管理端
     * 根据id获取用户义工总时长
     * @param userId
     * @return
     */
    @GetMapping("/getVolunteerValueById/{userId}")
    @Operation(summary = "义工总时长")
    public Result<Integer> getVolunteerValueById(@PathVariable("userId") Long userId){
        return Result.success(volunteerService.getVolunteerValueById(userId));
    }

    /**
     * 用户端
     * 根据id查询自己报名的义工信息
     * @return
     */
    @GetMapping("/getVolunteerByUserId")
    @Operation(summary = "用户端查询自己报名的义工信息")
    public Result<PageResult<UserAndVolunteerVO>> getVolunteerByUserId(VolunteerQuery query){
        return Result.success(volunteerService.getVolunteerByUserId(query));
    }

}
