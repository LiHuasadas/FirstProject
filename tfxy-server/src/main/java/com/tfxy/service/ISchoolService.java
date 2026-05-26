package com.tfxy.service;
import com.tfxy.dto.SchoolFromDTO;
import com.tfxy.entity.School;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.query.SchoolQuery;
import com.tfxy.result.PageResult;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.SchoolVO;
import com.tfxy.vo.UserAndSchoolVO;

/**
 * <p>
 * 学校信息 服务类
 * </p>
 * @author author
 * @since 2025-12-02
 */
public interface ISchoolService extends IService<School> {

    UserAndSchoolVO getSchoolAndUser(String idNumber);

    void addSchoolClass(SchoolFromDTO schoolFromDTO);

    PageResult<SchoolVO> querySchoolClass(SchoolQuery query);

    SchoolVO getSchoolClassById(Long schoolId);

    PageResult<UserAndSchoolVO> querySchoolClassStudent(SchoolQuery query);

    void updateSchoolClass(SchoolFromDTO schoolFromDTO);

    void joinSchoolClass(Long schoolId);
}
