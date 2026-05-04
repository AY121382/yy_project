//package com.itbaima.mapper;
//
//import com.itbaima.pojo.User;
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Mapper
//public interface UserMapper {
////    // 获取总记录数
////    @Select("select count(*) from tlias.user")
////    public Long count();
////
////    // 分页查询，获取列表数据
////    @Select("select * from tlias.user limit @#{start},#{pageSize}")
////    public List<User> page(Integer start,Integer pageSize);
//
//    //条件分页查询
////    @Select("select * from tlias.user")
//    public List<User> list(@Param("name")String name,
//                           @Param("gender")Short gender,
//                           @Param("begin") LocalDate begin,
//                           @Param("end") LocalDate end);
//
//    //实现批量删除操作
//    void delete(@Param("ids") List<Integer> ids);
//
//    //新增用户
//    void insert(User user);
//
//    //根据id查询用户
//    @Select("select * from tlias.user where id = #{id}")
//    User getById(@Param("id") Integer id);
//
//    //更新用户信息
//    void update(User user);
//
//    //根据用户名和密码来查询用户
//    @Select("select * from tlias.user where username=#{username} and password=#{password}")
//    User getByUsernameAndPassword(User user);
//
//    //根据用户名查询用户
//    @Select("SELECT * FROM tlias.user WHERE username = #{username}")
//    User findByUsername(@Param("username") String username);
//
//
//}
