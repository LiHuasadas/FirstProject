package com.tfxy.mapper;

import com.tfxy.entity.InteractionReply;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 义工互动问题的回答或评论 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
public interface InteractionReplyMapper extends BaseMapper<InteractionReply> {

    @Delete("delete from interaction_reply where question_id = #{id}")
    void deleteQuestionById(Long id);

    @Select("select * from interaction_reply where id = #{latestAnswerId}")
    InteractionReply getByReplyUserId(Long latestAnswerId);

}
