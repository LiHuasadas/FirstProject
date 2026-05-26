package com.tfxy.mapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tfxy.annotation.AutoFill;
import com.tfxy.dto.SchoolFromDTO;
import com.tfxy.entity.School;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tfxy.entity.UserSchool;
import com.tfxy.enumeration.OperationType;
import com.tfxy.query.SchoolQuery;
import com.tfxy.vo.UserAndSchoolVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 学校信息 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface SchoolMapper extends BaseMapper<School> {

    /**
     * 新增学校班级信息
     * @param school
     */
    @AutoFill(value = OperationType.INSERT)
    @Insert("INSERT INTO school(school_name, campus, college, counselor, education, grade, class_name,create_time,update_time,create_user,update_user) " +
            "VALUES(#{schoolName}, #{campus}, #{college}, #{counselor}, #{education}, #{grade}, #{className}" +
            ",#{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void addSchoolClass(School school);

    Page<UserAndSchoolVO> queryPageOrderAndStudent(Page<UserAndSchoolVO> page, @Param("query")SchoolQuery query);

    @AutoFill(OperationType.UPDATE)
    @Update("UPDATE school SET school_name = #{schoolName}, campus = #{campus}, college = #{college}, " +
            "counselor = #{counselor}, education = #{education}, grade = #{grade}, class_name = #{className}, " +
            "update_time = #{updateTime}, update_user = #{updateUser} WHERE id = #{id}")
    void updateSchoolClass(School school);



}
