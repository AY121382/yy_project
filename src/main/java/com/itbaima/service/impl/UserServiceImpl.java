//package com.itbaima.service.impl;
//
//import com.github.pagehelper.Page;
//import com.github.pagehelper.PageHelper;
//import com.itbaima.mapper.UserMapper;
//import com.itbaima.pojo.PageBean;
//import com.itbaima.pojo.User;
//import com.itbaima.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    //条件分页查询
//    @Override
//    public PageBean page(Integer page, Integer pageSize,String name, Short gender, LocalDate begin, LocalDate end) {
//        PageHelper.startPage(page,pageSize);
//
//        List<User> userList =    userMapper.list(name, gender, begin, end);
//        Page<User> p= (Page<User>) userList;
//
//        PageBean pageBean=new PageBean(p.getTotal(),p.getResult());
//
//        return pageBean;
//
////        //1.获取总记录数
////        Long count= userMapper.count();
////
////        //2.获取分页查询列表
////        Integer start=  (page-1) * pageSize;
////
////        List<User> userList = userMapper.page(start,pageSize);
////
////        //3.封装pageBean对象
////        PageBean pageBean= new PageBean(count,userList);
////        return pageBean;
//    }
//
//
//    //批量删除方法
//    @Override
//    public void delete(List<Integer> ids) {
//        userMapper.delete(ids);
//    }
//
//    //新增用户
//    @Override
//    public void save(User user) {
//        user.setCreateTime(LocalDateTime.now());
//        user.setUpdateTime(LocalDateTime.now());
//
//        userMapper.insert(user);
//    }
//
//    //查询用户信息
//    @Override
//
//    public User getById(Integer id) {
//        return userMapper.getById(id);
//    }
//
//    //修改用户信息
//    @Override
//    public void update(User user) {
//         user.setUpdateTime(LocalDateTime.now());
//
//         userMapper.update(user);
//
//    }
//
//    //用户登录操作
//    @Override
//    public User login(User user) {
//        return userMapper.getByUsernameAndPassword(user);
//    }
//
//    //用户注册操作
//
//    @Override
//    public void register(User user) {
//        user.setCreateTime(LocalDateTime.now());
//        user.setUpdateTime(LocalDateTime.now());
//
//        userMapper.insert(user);
//    }
//
//    @Override
//    public boolean usernameExists(String username) {
//        return userMapper.findByUsername(username) != null;
//    }
//
//}
