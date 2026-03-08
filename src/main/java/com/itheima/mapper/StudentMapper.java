package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> list(StudentQueryParam param);

    void delete(List<Integer> ids);

    void insertBatch(Student student);

    @Select("select * from student where id = #{id}")
    Student findById(Integer id);


    void update(Student student);

    @Update("update student set violation_count = violation_count + 1 , violation_score = violation_score + #{score} , " +
            "update_time = now() where id = #{id}")
    void updateViolationCountAndScore(Integer id, Integer score);

    /* 统计各学历人数 */
    @MapKey("degree")
    List<Map> countStudentDegreeData();

    /* 统计班级人数*/
    @Select("select c.name cname , count(s.id) scount from clazz c  left join student s on s.clazz_id = c.id group by c.name order by count(s.id) desc")
    List<Map<String,Object>> countStudentClazzData();

    @Select("select count(*) from student where clazz_id = #{id}")
    Integer countByClazzId(Integer id);
}
