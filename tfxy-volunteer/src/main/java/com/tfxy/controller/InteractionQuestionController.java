package com.tfxy.controller;
import com.tfxy.dto.QuestionFromDTO;
import com.tfxy.query.QuestionPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.IInteractionQuestionService;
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
@RequestMapping("/volunteer/question")
@Tag(name = "义工的互动提问的问题表")
public class InteractionQuestionController {

    private final IInteractionQuestionService questionService;

    /**用户端
     * 新增提问
     */
    @Operation(summary = "新增提问")
    @PostMapping("/add")
    public void saveQuestion(@Valid @RequestBody QuestionFromDTO questionDTO){
        questionService.saveQuestion(questionDTO);
    }
    /**用户端
     * 修改提问
     */
    @Operation(summary = "修改提问")
    @PutMapping("/updateQuestion")
    public void updateQuestion(@Valid @RequestBody QuestionFromDTO questionDTO){
        questionService.updateQuestion(questionDTO);
    }
    /**用户端
     * 分页查询互动问题
     */
    @Operation(summary = "分页查询互动问题")
    @GetMapping("page")
    public Result<PageResult<QuestionVO>> queryQuestionPage(QuestionPageQuery query) throws BadRequestException {
        return Result.success(questionService.queryQuestionPage(query));
    }
    /**用户端
     * 根据id查询问题详情
     */
    @Operation(summary = "根据id查询问题详情")
    @GetMapping("/queryQuestionById/{id}")
    public Result<QuestionVO> queryQuestionById(@PathVariable("id") Long id){
        return Result.success(questionService.queryQuestionById(id));
    }
    /**用户端
     * 根据id删除我的问题
     */
    @Operation(summary = "根据id查询删除我的问题")
    @DeleteMapping("/{id}")
    public void deleteQuestionById(@PathVariable("id") Long id){
        questionService.deleteQuestionById(id);
    }
    /**用户端
     * 根据id分页展示我的问题
     */
    @Operation(summary = "根据id分页展示我的问题")
    @GetMapping("/queryMyQuestion")
    public Result<PageResult<QuestionVO>> queryMyQuestion(){
        return Result.success(questionService.queryMyQuestion());
    }
}
