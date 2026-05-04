//package com.itbaima.controller;
//
//import com.itbaima.pojo.PageBean;
//import com.itbaima.pojo.Result;
//import com.itbaima.pojo.User;
//import com.itbaima.service.UserService;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.ibatis.annotations.Delete;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@Slf4j
//@RequestMapping("/users")
//
//public class UserController {
////    private static Logger log= LoggerFactory.getLogger(DeptController.class);
//    @Autowired
//    private UserService userService;
//
////    @RequestMapping("/users")
////    public Result list(){
////        log.info("查询全部用户数据");
////        return Result.success();
////    }
//
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize, String name, Short gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
//        log.info("分页查询，参数：{}，{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//
//        // 调用Service分页查询
//        PageBean pageBean=  userService.page(page,pageSize,name,gender,begin,end);
//        return  Result.success(pageBean);
//    }
//
//    //删除用户
//    @DeleteMapping("/{ids}")
//    public Result delete(@PathVariable List<Integer> ids){
//        log.info("批量删除操作,ids:{}",ids);
//        userService.delete(ids);
//        return Result.success();
//    }
//
//    //新增用户
//    @PostMapping
//    public Result save(@RequestBody User user){
//        log.info("新增用户，user:{}",user);
//        userService.save(user);
//        return Result.success();
//    }
//
//    //查询回显
//    @GetMapping({"/{id}"})
//    public Result getById(@PathVariable Integer id)
//    {
//        log.info("根据ID查询用户信息,id:{}",id);
//        User user=userService.getById(id);
//        return Result.success(user);
//    }
//
//    //修改用户信息
//    @PutMapping
//    public Result update(@RequestBody User user){
//        log.info("更新用户信息：{}",user);
//
//        userService.update(user);
//
//        return Result.success();
//    }
//
//
//
//}

