package com.tfxy.service;

import com.tfxy.dto.ReplyDTO;
import com.tfxy.entity.InteractionReply;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.query.ReplyPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.vo.ReplyVO;
import jakarta.validation.Valid;

/**
 * <p>
 * 义工互动问题的回答或评论 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
public interface IInteractionReplyService extends IService<InteractionReply> {


    void saveReply(@Valid ReplyDTO replyDTO);

    PageResult<ReplyVO> listPage(ReplyPageQuery query);

    void updateHidden(Long id, Boolean hidden);
}
