//package com.itbaima.controller;
//
//import com.itbaima.pojo.Result;
//import com.itbaima.pojo.User;
//import com.itbaima.service.UserService;
//import com.itbaima.utils.JwtUtils;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Slf4j
//@RestController
//public class LoginController {
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/login")
//    public Result login(@RequestBody User user){
//        log.info("用户登录:{}",user);
//        User u= userService.login(user);
//
//        //登陆成功，生成令牌，下发令牌
//        if(u!=null){
//            Map<String, Object> claims = new HashMap<>();
//            claims.put("id",u.getId());
//            claims.put("name",u.getName());
//            claims.put("username",u.getUsername());
//
//            String jwt = JwtUtils.generateJwt(claims);//jwt包含了当前登录的用户信息
//            return Result.success(jwt);
//        }
//
//        //登陆失败，返回错误信息
//        return Result.error("用户名或密码错误");
//    }
//
//}
