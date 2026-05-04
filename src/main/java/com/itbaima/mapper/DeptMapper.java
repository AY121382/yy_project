//package com.itbaima.mapper;
//
//import com.itbaima.pojo.Dept;
//import org.apache.ibatis.annotations.Delete;
//import org.apache.ibatis.annotations.Insert;
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Select;
//
//import java.util.List;
//
//@Mapper
//public interface  DeptMapper {
////查询全部部门数据
//
//    @Select("select * from tlias.dept")
//    List<Dept> list();
//
//    @Delete("delete from tlias.dept where id= #{id}")
//    void deleteById(Integer id);
//
//    //新增部门信息
//    @Insert("insert into tlias.dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
//    void insert(Dept dept);
//
//    @Select("select * from tlias.dept where id= #{id}")
//    Dept getDeptById(Integer id);
//
////    void updateDept(Dept dept);
//}
