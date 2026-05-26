package com.tfxy.controller;


import com.tfxy.dto.ReplyDTO;
import com.tfxy.query.ReplyPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.IInteractionReplyService;
import com.tfxy.vo.ReplyVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 义工互动问题的回答或评论 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/volunteer/reply")
@Tag(name = "义工互动问题的回答或评论")
public class InteractionReplyController {


    private final IInteractionReplyService replyService;

    /**用户端，管理端
     * 新增评论
     */
    @Operation(summary = "新增评论")
    @PostMapping("/add")
    public void saveReply(@Valid @RequestBody ReplyDTO replyDTO){
        replyService.saveReply(replyDTO);
    }

    /**管理端和用户端 （用户端不展示hidden为true的数据）
     * 分页查询回答或评论列表
     */
    @Operation(summary = "分页查询回答或评论列表")
    @GetMapping("/page")
    public Result<PageResult<ReplyVO>> listPage(ReplyPageQuery query){

        return Result.success(replyService.listPage(query));
    }

    /**管理端
     * 显示或隐藏评论
     */
    @Operation(summary = "显示或隐藏评论")
    @PutMapping("/{id}/hidden/{hidden}")
    public void updateHidden(@PathVariable Long id, @PathVariable Boolean hidden){
        replyService.updateHidden(id, hidden);
    }
}
