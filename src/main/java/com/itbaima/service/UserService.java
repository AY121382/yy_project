//package com.itbaima.service;
//
//import com.itbaima.pojo.PageBean;
//import com.itbaima.pojo.User;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Service
//public interface UserService {
//
//    //条件分页查询
//    PageBean page(Integer page, Integer pageSize,String name, Short gender, LocalDate begin, LocalDate end);
//
//    //批量删除操作
//    void delete(List<Integer> ids);
//
//    //新增用户
//    void save(User user);
//
//    //根据id来查询用户
//    User getById(Integer id);
//
//    //修改用户信息
//    void update(User user);
//
//    //用户登录操作
//    User login(User user);
//
//    //用户注册操作
//    void register(User user);
//
//    //根据用户名查询用户
//    boolean usernameExists(String username);
//}
