//package com.itbaima.controller;
//
//import com.itbaima.pojo.Result;
//import com.itbaima.pojo.User;
//import com.itbaima.service.UserService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@Slf4j
//@RestController
//public class SignupController {
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/signup")
//    public Result register(@RequestBody User user) {
//        if (userService.usernameExists(user.getUsername())) {
//            return Result.error("该用户名已经存在，可直接登录");
//        }
//        userService.register(user);
//        return Result.success("注册成功");
//    }
//
////    @Autowired
////    private UserService userService;
////
//////    @PostMapping("/signup")
//
//}
