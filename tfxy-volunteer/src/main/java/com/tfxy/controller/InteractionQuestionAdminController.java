package com.tfxy.controller;
import com.baomidou.mybatisplus.extension.plugins.pagination.PageDTO;
import com.tfxy.dto.QuestionFromDTO;
import com.tfxy.query.QuestionAdminPageQuery;
import com.tfxy.query.QuestionPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.IInteractionQuestionService;
import com.tfxy.vo.QuestionAdminVO;
import com.tfxy.vo.QuestionVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 义工的互动提问的问题表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/volunteer/adminQuestion")
@Tag(name = "管理端-互动问题接口")
public class InteractionQuestionAdminController {

    private final IInteractionQuestionService questionService;

    /**管理端
     * 分页查询互动问题
     * @param query
     * @return
     */
    @Operation(summary = "管理端分页查询互动问题")
    @GetMapping("page")
    public Result<PageResult<QuestionAdminVO>> queryQuestionPageAdmin(QuestionAdminPageQuery query){
        return Result.success(questionService.queryQuestionPageAdmin(query));
    }
    /**管理端
     * 隐藏或显示问题
     * @return
     */
    @Operation(summary = "管理端隐藏或显示问题")
    @PutMapping("/questions/{id}/hidden/{hidden}")
    public Result updateQuestionHidden(@PathVariable Long id, @PathVariable Boolean hidden){
        questionService.updateQuestionHidden(id, hidden);
        return Result.success("操作成功");
    }

    /**管理端
     * 根据id查询问题详情
     * @param id
     * @return
     */
    @Operation(summary = "根据id查询问题详情")
    @GetMapping("/questions/{id}")
    public Result<QuestionVO> queryQuestionsById(@PathVariable Long id){
        return Result.success(questionService.queryQuestionsById(id));
    }
}
