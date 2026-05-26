package com.tfxy.controller;
import com.tfxy.dto.SchoolFromDTO;
import com.tfxy.query.SchoolQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.ISchoolService;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.SchoolVO;
import com.tfxy.vo.UserAndSchoolVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 学校信息 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@RestController
@Tag(name = "学校班级信息接口")
@RequestMapping("/school")
public class SchoolController {

    private final ISchoolService schoolService;

    /**用户端，管理端
     * 获取学校班级信息 根据学号
     * @param idNumber
     * @return
     */
    @Operation(summary = "获取学校与用户信息")
    @GetMapping("/getSchoolAndUser/{idNumber}")
    public Result<UserAndSchoolVO> getSchoolAndUser(@PathVariable("idNumber") String idNumber){
        return Result.success(schoolService.getSchoolAndUser(idNumber));
    }
    /**管理端
     * 新增学校班级信息
     */
    @Operation(summary = "新增学校班级信息")
    @PostMapping("/addSchoolClass")
    public Result addSchoolClass(@RequestBody SchoolFromDTO schoolFromDTO){
        schoolService.addSchoolClass(schoolFromDTO);
        return Result.success();
    }
    /**管理端
     * 条件分页查询学校班级信息
     */
    @Operation(summary = "条件分页查询学校班级信息")
    @GetMapping("/querySchoolClass")
    public Result<PageResult<SchoolVO>> querySchoolClass(SchoolQuery query){
        return Result.success(schoolService.querySchoolClass(query));
    }
    /**管理端,用户端
     * 根据schoolId查询学校班级详细信息
     */
    @Operation(summary = "根据schoolId查询学校班级详细信息")
    @GetMapping("/getSchoolClassById/{schoolId}")
    public Result<SchoolVO> getSchoolClassById(@PathVariable("schoolId") Long schoolId){
        return Result.success(schoolService.getSchoolClassById(schoolId));
    }
    /**管理端
     * 根据schoolId条件分页查询该学校班级的学生详细信息
     */
    @Operation(summary = "根据schoolId条件分页查询该学校班级的学生详细信息")
    @GetMapping("/querySchoolClassStudent")
    public Result<PageResult<UserAndSchoolVO>> querySchoolClassStudent(SchoolQuery query){
        return Result.success(schoolService.querySchoolClassStudent(query));
    }
    //启用禁用学生账号
    //根据userId查询学生详情
    /**管理端
     * 修改学校班级信息
     */
    //回显表单与新增表单的数据格式要一样 根据schoolId查询学校班级详细信息
    @Operation(summary = "修改学校班级信息")
    @PutMapping("/updateSchoolClass")
    public Result updateSchoolClass(@RequestBody SchoolFromDTO schoolFromDTO){
        schoolService.updateSchoolClass(schoolFromDTO);
        return Result.success();
    }
    /**用户端
     * 用户加入班级
     */
    @Operation(summary = "用户加入班级")
    @PostMapping("/joinSchoolClass/{schoolId}")
    public Result joinSchoolClass(@PathVariable("schoolId") Long schoolId){
        schoolService.joinSchoolClass(schoolId);
        return Result.success();
    }
}
