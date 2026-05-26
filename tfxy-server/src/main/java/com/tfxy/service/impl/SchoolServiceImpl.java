package com.tfxy.service.impl;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tfxy.api.client.AdminClient;
import com.tfxy.api.client.UserClient;
import com.tfxy.context.BaseContext;
import com.tfxy.dto.SchoolFromDTO;
import com.tfxy.entity.School;
import com.tfxy.entity.UserSchool;
import com.tfxy.entity.Volunteer;
import com.tfxy.mapper.SchoolMapper;
import com.tfxy.query.SchoolQuery;
import com.tfxy.result.PageResult;
import com.tfxy.service.ISchoolService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.service.IUserSchoolService;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.SchoolVO;
import com.tfxy.vo.UserAndSchoolVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 学校信息 服务实现类
 * </p>
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@Service
public class SchoolServiceImpl extends ServiceImpl<SchoolMapper, School> implements ISchoolService {

    private final AdminClient adminClient;
    private final UserClient userClient;
    private final SchoolMapper schoolMapper;
    private final IUserSchoolService userSchoolService;
    /**
     * 获取学校班级信息
     * @param idNumber
     * @return
     */
    @Override
    public UserAndSchoolVO getSchoolAndUser(String idNumber) {

        UserAndSchoolVO schoolAndUser = userSchoolService.getSchoolAndUser(idNumber);

        School school = getById(schoolAndUser.getSchoolId());
        BeanUtil.copyProperties(school, schoolAndUser);
        return schoolAndUser;
    }
    /**
     * 添加学校班级信息
     * @param schoolFromDTO
     */
    @Override
    public void addSchoolClass(SchoolFromDTO schoolFromDTO) {
        School school = BeanUtil.copyProperties(schoolFromDTO, School.class);
        schoolMapper.addSchoolClass(school);
    }
    /**
     * 查询学校班级信息
     * @param query
     * @return
     */
    @Override
    public PageResult<SchoolVO> querySchoolClass(SchoolQuery query) {

        Page<School> page = query.toMpPageDefaultSortByCreateTimeDesc();

        Page<School> p = lambdaQuery()
                .like(query.getSchoolName() != null, School::getSchoolName, query.getSchoolName())
                .like(query.getCampus() != null,School::getCampus, query.getCampus())
                .like(query.getCollege()!=null,School::getCollege, query.getCollege())
                .like(query.getCounselor()!=null,School::getCounselor, query.getCounselor())
                .like(query.getEducation()!=null,School::getEducation, query.getEducation())
                .like(query.getGrade()!=null,School::getGrade, query.getGrade())
                .like(query.getClassName()!=null,School::getClassName, query.getClassName())
                .le(query.getCreateTime()!=null,School::getCreateTime, query.getCreateTime())
                .le(query.getUpdateTime()!=null,School::getUpdateTime, query.getUpdateTime())
                .page(page);
        if(BeanUtil.isEmpty(p)){
            //创建空的 Page 对象
            Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
            emptyPage.setTotal(0L);
            return PageResult.empty(emptyPage);
        }
        return PageResult.of(p, SchoolVO.class);
    }
    /**
     * 根据id查询学校班级信息
     * @param schoolId
     * @return
     */
    @Override
    public SchoolVO getSchoolClassById(Long schoolId) {
        School school = getById(schoolId);
        SchoolVO schoolVO = BeanUtil.copyProperties(school, SchoolVO.class);
        schoolVO.setCreateName(adminClient.getAdminNameById(schoolVO.getCreateUser()).getName());
        schoolVO.setUpdateName(adminClient.getAdminNameById(schoolVO.getUpdateUser()).getName());
        return schoolVO;
    }

    /**
     * 查询学校班级信息及学生信息
     * @param query
     * @return
     */
    @Override
    public PageResult<UserAndSchoolVO> querySchoolClassStudent(SchoolQuery query) {
        Page<UserAndSchoolVO> page = new Page<>(query.getPageNo(), query.getPageSize());
        // 确保XML中有对应的分页查询语句
        Page<UserAndSchoolVO> result = schoolMapper.queryPageOrderAndStudent(page, query);
        return PageResult.of(result, UserAndSchoolVO.class);
    }

    @Override
    public void updateSchoolClass(SchoolFromDTO schoolFromDTO) {
        School school = BeanUtil.copyProperties(schoolFromDTO, School.class);
        schoolMapper.updateSchoolClass(school);
    }

    @Override
    public void joinSchoolClass(Long schoolId) {
        Long userId = BaseContext.getCurrentId();
        if(userId == null){
            throw new RuntimeException("用户未登录");
        }

        UserSchool userSchool = new UserSchool();
        userSchool.setIdNumber(userClient.getIdNumberById(userId).getData().getIdNumber());
        userSchool.setSchoolId(schoolId);

        userSchoolService.joinSchoolClass(userSchool);
    }

}
