package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

//    @Results(id = "deptMap", value = {
//            @Result(id = true, property = "id", column = "id"),
//            @Result(property = "createTime", column = "create_time"),
//            @Result(property = "updateTime", column = "update_time")
//    })
    @Select("select * from dept")
    public List<Dept> findAll();

    @Select("select * from dept where id = #{id}")
    public Dept findById(Integer id);

    @Delete("delete from dept where id = #{id}")
    public Integer deleteById(Integer id);

    @Insert("insert into dept values(null,#{name},#{createTime},#{updateTime})")
    public void insert(Dept dept);

    @Update("update dept set name = #{name} where id = #{id}")
    public void update(Dept dept);

}
