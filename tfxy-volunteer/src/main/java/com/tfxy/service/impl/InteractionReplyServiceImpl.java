package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tfxy.api.client.AdminClient;
import com.tfxy.api.client.UserClient;
import com.tfxy.context.BaseContext;
import com.tfxy.dto.ReplyDTO;
import com.tfxy.entity.InteractionQuestion;
import com.tfxy.entity.InteractionReply;
import com.tfxy.entity.User;
import com.tfxy.entity.Volunteer;
import com.tfxy.mapper.InteractionReplyMapper;
import com.tfxy.query.ReplyPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.service.IInteractionQuestionService;
import com.tfxy.service.IInteractionReplyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.vo.BusinessDataVO;
import com.tfxy.vo.QuestionAdminVO;
import com.tfxy.vo.ReplyVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 义工互动问题的回答或评论 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@RequiredArgsConstructor
@Service
public class InteractionReplyServiceImpl extends ServiceImpl<InteractionReplyMapper, InteractionReply> implements IInteractionReplyService {

    private final IInteractionQuestionService questionService;
    private final UserClient userClient;
    private final AdminClient adminClient;

    @Transactional
    @Override
    public void saveReply(ReplyDTO replyDTO) {
        Long UserId = BaseContext.getCurrentId();
        if(UserId == null){
            throw new RuntimeException("用户未登录");
        }
        InteractionReply reply = new InteractionReply();
        BeanUtil.copyProperties(replyDTO, reply);
        reply.setUserId(UserId);
        if (replyDTO.getIsStudent()) { //判断是否是学生
            if (replyDTO.getAnswerId() != null) { //判断是否是评论
                //修改上级评论的评论数
                InteractionReply interactionReply = lambdaQuery().eq(InteractionReply::getId, replyDTO.getAnswerId()).one();
                reply.setReplyTimes(interactionReply.getReplyTimes()+1);
                lambdaUpdate().set(InteractionReply::getReplyTimes, reply.getReplyTimes())
                        .eq(InteractionReply::getId, replyDTO.getAnswerId())
                        .update();
                //save(reply);
            }
            //不是评论，一级回答
            save(reply);
            questionService.updateLatestAnswer(reply);
        }
        if(!replyDTO.getIsStudent()) {
            //管理员回答或者评论
            if (replyDTO.getAnswerId() != null) { //判断是否是评论
                //修改上级评论的评论数
                InteractionReply interactionReply = lambdaQuery()
                        .eq(InteractionReply::getId, replyDTO.getAnswerId()).one();
                reply.setReplyTimes(interactionReply.getReplyTimes() + 1);
                lambdaUpdate().set(InteractionReply::getReplyTimes, reply.getReplyTimes())
                        .eq(InteractionReply::getId, replyDTO.getAnswerId())
                        .update();
                //save(reply);
            }
            //不是评论，一级回答
            save(reply);
        }
    }

    @Override
    public PageResult<ReplyVO> listPage(ReplyPageQuery query) {
            //查回答列表                     //查评论列表
        if(query.getQuestionId() == null && query.getAnswerId() == null){
            throw new RuntimeException("参数错误");
        }

        Page<InteractionReply> p = query.toMpPage("create_time", true);
        Page<InteractionReply> page = lambdaQuery()
                .eq(query.getQuestionId() != null,InteractionReply::getQuestionId,query.getQuestionId())
                .eq(query.getAnswerId() != null,InteractionReply::getAnswerId,query.getAnswerId())
                .eq(query.getIsAdmin(),InteractionReply::getHidden ,false)
                .page(p);
        List<InteractionReply> records = page.getRecords();

        // 3.准备VO需要的数据：用户数据
        Set<Long> userIds = new HashSet<>();
        Set<Long> targetUserIds = new HashSet<>();
        // 3.1.获取数据的id集合
        for (InteractionReply q : records) {
            if (!q.getAnonymity()) {
                userIds.add(q.getUserId());
            }
            targetUserIds.add(q.getTargetUserId());
        }
        // 3.2.根据id查询用户

        List<User> users = userClient.listByIds(userIds).getData();
        Map<Long, User> userMap = new HashMap<>(users.size());
        if (CollUtil.isNotEmpty(users)) {
            userMap = users.stream().collect(Collectors.toMap(User::getId, u -> u));
        }

        // 3.3.根据id查询被评论用户
        List<User> targetUsers = userClient.listByIds(targetUserIds).getData();
        Map<Long, User> argetUserMap = new HashMap<>(users.size());
        if (CollUtil.isNotEmpty(targetUsers)) {
            argetUserMap = targetUsers.stream().collect(Collectors.toMap(User::getId, u -> u));
        }
        // 4.封装VO
        List<ReplyVO> voList = new ArrayList<>(records.size());
        for (InteractionReply q : records) {
            // 4.1.将PO转VO，属性拷贝
            ReplyVO vo = BeanUtil.copyProperties(q, ReplyVO.class);
            voList.add(vo);
            // 4.2.用户信息
            User user = userMap.get(q.getUserId());
            if (user != null) {
                vo.setUserName(user.getName());
                vo.setUserImages(user.getUserImages());
            }
            User target = argetUserMap.get(q.getTargetUserId());
            if (target != null) {
                vo.setTargetUserName(target.getName());
                //vo.setTargetUserName(target.getUserImages());
            }

        }
        return PageResult.of(page, record -> {
            // 找到对应的已经处理好的 VO
            return voList.stream()
                    .filter(vo -> vo.getId().equals(record.getId()))
                    .findFirst()
                    .orElse(BeanUtil.copyProperties(record, ReplyVO.class));
        });
    }

    @Override
    public void updateHidden(Long id, Boolean hidden) {
        lambdaUpdate().set(InteractionReply::getHidden, hidden)
                .eq(InteractionReply::getId, id)
                .update();
    }


}
