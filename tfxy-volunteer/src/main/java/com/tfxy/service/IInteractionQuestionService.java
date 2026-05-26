package com.tfxy.service;

import com.tfxy.dto.QuestionFromDTO;
import com.tfxy.entity.InteractionQuestion;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.entity.InteractionReply;
import com.tfxy.query.QuestionAdminPageQuery;
import com.tfxy.query.QuestionPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.vo.QuestionAdminVO;
import com.tfxy.vo.QuestionVO;
import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;

/**
 * <p>
 * 义工的互动提问的问题表 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
public interface IInteractionQuestionService extends IService<InteractionQuestion> {

    void saveQuestion(@Valid QuestionFromDTO questionDTO);

    void updateQuestion(@Valid QuestionFromDTO questionDTO);

    PageResult<QuestionVO> queryQuestionPage(QuestionPageQuery query) throws BadRequestException;

    QuestionVO queryQuestionById(Long id);

    void deleteQuestionById(Long id);

    PageResult<QuestionAdminVO> queryQuestionPageAdmin(QuestionAdminPageQuery query);

    void updateQuestionHidden(Long id, Boolean hidden);

    QuestionVO queryQuestionsById(Long id);

    void updateLatestAnswer(InteractionReply reply);

    PageResult<QuestionVO> queryMyQuestion();
}
