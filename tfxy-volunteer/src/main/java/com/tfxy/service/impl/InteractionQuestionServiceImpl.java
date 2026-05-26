package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.plugins.pagination.PageDTO;
import com.tfxy.api.client.AdminClient;
import com.tfxy.api.client.UserClient;
import com.tfxy.api.client.VolunteerClient;
import com.tfxy.context.BaseContext;
import com.tfxy.dto.QuestionFromDTO;
import com.tfxy.dto.UserFromDTO;
import com.tfxy.entity.*;
import com.tfxy.mapper.InteractionQuestionMapper;
import com.tfxy.mapper.InteractionReplyMapper;
import com.tfxy.query.QuestionAdminPageQuery;
import com.tfxy.query.QuestionPageQuery;
import com.tfxy.result.PageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.IInteractionQuestionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.service.IInteractionReplyService;
import com.tfxy.service.IVolunteerService;
import com.tfxy.vo.BusinessDataVO;
import com.tfxy.vo.QuestionAdminVO;
import com.tfxy.vo.QuestionVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 义工的互动提问的问题表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@RequiredArgsConstructor
@Service
public class InteractionQuestionServiceImpl extends ServiceImpl<InteractionQuestionMapper, InteractionQuestion> implements IInteractionQuestionService {

    private final IVolunteerService volunteerService;
    private final InteractionReplyMapper replyMapper;
    private final UserClient userClient;
    private final AdminClient adminClient;

    @Override
    public void saveQuestion(QuestionFromDTO questionDTO) {
        // 1.获取登录用户
        Long userId = BaseContext.getCurrentId();
        // 2.数据转换
        InteractionQuestion question = BeanUtil.copyProperties(questionDTO, InteractionQuestion.class);
        // 3.补充数据
        question.setUserId(userId);
        // 4.保存问题
        save(question);
    }
    @Override
    public void updateQuestion(QuestionFromDTO questionDTO) {
        // 1.获取登录用户
        Long userId = BaseContext.getCurrentId();
        // 2.数据转换
        InteractionQuestion question = BeanUtil.copyProperties(questionDTO, InteractionQuestion.class);
        // 3.补充数据
        question.setUserId(userId);
        question.setId(questionDTO.getId());

        // 4.保存问题
        updateById(question);
//        lambdaUpdate()
//                .set(InteractionQuestion::getTitle, question.getTitle())
//                .set(InteractionQuestion::getDescription, question.getDescription())
//                .set(InteractionQuestion::getAnonymity, question.getAnonymity())
//                .eq(InteractionQuestion::getId, question.getId())
//                .eq(InteractionQuestion::getUserId, userId) // 确保只能更新自己的问题
//                .update();
    }
    @Override
    public PageResult<QuestionVO> queryQuestionPage(QuestionPageQuery query) throws BadRequestException {
        // 1.参数校验，volunteerId不能为空
        Long volunteerId = query.getVolunteerId();
        if (volunteerId == null) {
            throw new BadRequestException("volunteerId不能为空");
        }
        Page<InteractionQuestion> p = query.toMpPageDefaultSortByCreateTimeDesc();
        // 2.分页查询
        Page<InteractionQuestion> page = lambdaQuery()
                .select(InteractionQuestion.class, info -> !info.getProperty().equals("description"))
                .eq(query.getOnlyMine(), InteractionQuestion::getUserId, BaseContext.getCurrentId())
                .eq(InteractionQuestion::getVolunteerId, volunteerId)
                .eq(InteractionQuestion::getHidden, false)
                .page(p);
        List<InteractionQuestion> records = page.getRecords();
        if (records == null || records.isEmpty()) {
            //创建空的 Page 对象
            Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
            emptyPage.setTotal(0L);
            return PageResult.empty(emptyPage);
        }
        // 3.根据id查询提问者和最近一次回答的信息
        Set<Long> userIds = new HashSet<>();
        Set<Long> answerIds = new HashSet<>();
        // 3.1.得到问题当中的提问者id和最近一次回答的id
        for (InteractionQuestion q : records) {
            if(!q.getAnonymity()) { // 只查询非匿名的问题
                userIds.add(q.getUserId());
            }
            answerIds.add(q.getLatestAnswerId());
        }
        // 3.2.根据id查询最近一次回答
        answerIds.remove(null);//先删除 null 元素，再判断集合是否非空
        Map<Long, InteractionReply> replyMap = new HashMap<>(answerIds.size());
        if(CollUtil.isNotEmpty(answerIds)) {
            List<InteractionReply> replies = replyMapper.selectBatchIds(answerIds);
            for (InteractionReply reply : replies) {
                replyMap.put(reply.getId(), reply);
                if(!reply.getAnonymity()){ // 匿名用户不做查询
                    userIds.add(reply.getUserId());
                }
            }
        }
        // 3.3.根据id查询用户信息（提问者）
        userIds.remove(null);
        Map<Long, User> userMap = new HashMap<>(userIds.size());
        if(CollUtil.isNotEmpty(userIds)) {
            List<User> users = userClient.listByIds(userIds).getData();
            userMap = users.stream()
                    .collect(Collectors.toMap(User::getId, u -> u));
        }
        // 4.封装VO
        List<QuestionVO> voList = new ArrayList<>(records.size());
        for (InteractionQuestion r : records) {
            // 4.1.将PO转为VO
            QuestionVO vo = BeanUtil.copyProperties(r, QuestionVO.class);
            vo.setUserId(null);
            voList.add(vo);
            // 4.2.封装提问者信息
            if(!r.getAnonymity()){
                User user = userMap.get(r.getUserId());
                if (user != null) {
                    vo.setUserId(user.getId());
                    vo.setUserName(user.getName());
                    vo.setUserImages(user.getUserImages());
                }
            }
            // 4.3.封装最近一次回答的信息
            InteractionReply reply = replyMap.get(r.getLatestAnswerId());
            if (reply != null) {
                vo.setLatestReplyContent(reply.getContent());
                if(!reply.getAnonymity()){// 匿名用户直接忽略
                    User user = userMap.get(reply.getUserId());
                    vo.setLatestReplyUser(user.getName());
                }
            }
        }
        return PageResult.of(page, record -> {
            // 找到对应的已经处理好的 VO
            return voList.stream()
                    .filter(vo -> vo.getId().equals(record.getId()))
                    .findFirst()
                    .orElse(BeanUtil.copyProperties(record, QuestionVO.class));
        });
    }
    @Override
    public QuestionVO queryQuestionById(Long id) {
        // 1.根据id查询数据
        InteractionQuestion question = getById(id);
        // 2.数据校验
        if(question == null || question.getHidden()){
            // 没有数据或者是被隐藏了
            return null;
        }
        // 3.查询提问者信息
        User user = null;
        if(!question.getAnonymity()){
            user = userClient.getIdNumberById(question.getUserId()).getData();
        }
        // 4.封装VO
        QuestionVO vo = BeanUtil.copyProperties(question, QuestionVO.class);
        if (user != null) {
            vo.setUserName(user.getName());
            vo.setUserImages(user.getUserImages());
        }
        return vo;
    }

    @Transactional
    @Override
    public void deleteQuestionById(Long id) {
        removeById(id);
        replyMapper.deleteQuestionById(id);
    }

    @Override
    public PageResult<QuestionAdminVO> queryQuestionPageAdmin(QuestionAdminPageQuery query) {
        // 1.处理义工名称，得到义工id
        List<Long> volunteerIds = null;
        if (StringUtils.isNotBlank(query.getVolunteerTitle())) {
            volunteerIds = volunteerService.queryVolunteerTitle(query.getVolunteerTitle());
            if (CollUtil.isEmpty(volunteerIds)) {
                //创建空的 Page 对象
                Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
                emptyPage.setTotal(0L);
                return PageResult.empty(emptyPage);
            }
        }
        // 2.分页查询
        Integer status = query.getStatus();
        LocalDateTime begin = query.getBeginTime();
        LocalDateTime end = query.getEndTime();
        Page<InteractionQuestion> page = lambdaQuery()
                .in(CollUtil.isNotEmpty(volunteerIds),InteractionQuestion::getVolunteerId, volunteerIds)
                .eq(status != null, InteractionQuestion::getStatus, status)
                .gt(begin != null, InteractionQuestion::getCreateTime, begin)
                .lt(end != null, InteractionQuestion::getCreateTime, end)
                .page(query.toMpPageDefaultSortByCreateTimeDesc());
        List<InteractionQuestion> records = page.getRecords();
        if (CollUtil.isEmpty(records)) {
            return PageResult.empty(page);
        }

        // 3.准备VO需要的数据：用户数据、义工数据
        Set<Long> userIds = new HashSet<>();
        Set<Long> vIds = new HashSet<>();
        // 3.1.获取各种数据的id集合
        for (InteractionQuestion q : records) {
            userIds.add(q.getUserId());
            vIds.add(q.getVolunteerId());
        }

        // 3.2.根据id查询用户
        List<User> users = userClient.listByIds(userIds).getData();
        Map<Long, User> userMap = new HashMap<>(users.size());
        if (CollUtil.isNotEmpty(users)) {
            userMap = users.stream().collect(Collectors.toMap(User::getId, u -> u));
        }

        // 3.3.根据id查询义工
        List<BusinessDataVO> vInfos =volunteerService.getVolunteerInfoList(vIds);
        Map<Long, BusinessDataVO> vInfoMap = new HashMap<>(vInfos.size());
        if (CollUtil.isNotEmpty(vInfos)) {
            vInfoMap = vInfos.stream().collect(Collectors.toMap(BusinessDataVO::getId, c -> c));
        }
        List<Long> createIds = vInfos.stream()
                .map(BusinessDataVO::getCreateUser)
                .collect(Collectors.toList());
        Map<Long, String> createName =adminClient.getBatchNameById(createIds);

        // 4.封装VO
        List<QuestionAdminVO> voList = new ArrayList<>(records.size());
        for (InteractionQuestion q : records) {
            // 4.1.将PO转VO，属性拷贝
            QuestionAdminVO vo = BeanUtil.copyProperties(q, QuestionAdminVO.class);
            voList.add(vo);
            // 4.2.用户信息
            User user = userMap.get(q.getUserId());
            if (user != null) {
                vo.setUserName(user.getName());
            }
            // 4.3.义工信息以及分类信息
            BusinessDataVO vInfo = vInfoMap.get(q.getVolunteerId());
            if (vInfo != null) {
                vo.setVolunteerName(vInfo.getTitle());
                vo.setVolunteerCreateName(createName.get(vInfo.getCreateUser()));
            }
        }
        return PageResult.of(page, record -> {
            // 找到对应的已经处理好的 VO
            return voList.stream()
                    .filter(vo -> vo.getId().equals(record.getId()))
                    .findFirst()
                    .orElse(BeanUtil.copyProperties(record, QuestionAdminVO.class));
        });
    }

    @Override
    public void updateQuestionHidden(Long id, Boolean hidden) {
        lambdaUpdate().set(InteractionQuestion::getHidden, hidden)
                .eq(InteractionQuestion::getId, id)
                .update();
    }

    @Override
    public QuestionVO queryQuestionsById(Long id) {

        InteractionQuestion question = getById(id);
        if (question == null) {
            return null;
        }

        Volunteer volunteer = volunteerService.getById(question.getVolunteerId());
        Admin adminName = adminClient.getAdminNameById(volunteer.getCreateUser());

        QuestionVO vo = BeanUtil.copyProperties(question, QuestionVO.class);
        User user = userClient.listByIds(Collections.singleton(vo.getUserId())).getData().get(0);

        if (question.getLatestAnswerId() != null) {
            InteractionReply byId = replyMapper.getByReplyUserId(question.getLatestAnswerId());
            String name = userClient.listByIds(Collections.singleton(byId.getUserId())).getData().get(0).getName();
            vo.setLatestReplyUser(name);
            vo.setLatestReplyContent(byId.getContent());
        }

        if (user != null) {
            if (!question.getAnonymity()) {
                vo.setUserName(user.getName());
                vo.setUserImages(user.getUserImages());
            }
        }

        vo.setVolunteerName(volunteer.getTitle());
        vo.setVolunteerCreateName(adminName.getName());
        lambdaUpdate().set(InteractionQuestion::getStatus, 1)
                .eq(InteractionQuestion::getId, id)
                .update();
        return vo;
    }

    @Override
    public void updateLatestAnswer(InteractionReply reply) {
        if (reply == null) {
            return;
        }
        InteractionQuestion question = getById(reply.getQuestionId());
        question.setAnswerTimes(question.getAnswerTimes() + 1);
        lambdaUpdate().set(reply.getAnswerId() == null,InteractionQuestion::getLatestAnswerId, reply.getId())
                .set(InteractionQuestion::getAnswerTimes, question.getAnswerTimes())
                .set(InteractionQuestion::getStatus, 0)
                .eq(InteractionQuestion::getId, reply.getQuestionId())
                .update();
    }

    @Override
    public PageResult<QuestionVO> queryMyQuestion() {
        Long userId = BaseContext.getCurrentId();
        Page<InteractionQuestion> p = new PageQuery().toMpPageDefaultSortByCreateTimeDesc();
        Page<InteractionQuestion> page = lambdaQuery()
                .eq(InteractionQuestion::getUserId, userId)
                .page(p);
        List<InteractionQuestion> records = page.getRecords();
        if (CollUtil.isEmpty(records)) {
            return PageResult.empty(page);
        }
        // 正确封装VO列表
        List<QuestionVO> voList = new ArrayList<>(records.size());
        for (InteractionQuestion record : records) {
            QuestionVO vo = BeanUtil.copyProperties(record, QuestionVO.class);
            // 设置用户信息
            if (!record.getAnonymity()) {
                User user = userClient.getIdNumberById(record.getUserId()).getData();
                if (user != null) {
                    vo.setUserName(user.getName());
                    vo.setUserImages(user.getUserImages());
                }
            }
            voList.add(vo);
        }
        // 返回封装好的分页结果
        return new PageResult<>(page.getTotal(), page.getPages(), voList);
    }


}
