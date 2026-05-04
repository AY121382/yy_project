//package com.itbaima.controller;
//
//import com.itbaima.pojo.Demand;
//import com.itbaima.pojo.Result;
//import com.itbaima.service.DemandService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//public class DemandController {
//
//    @Autowired
//    private DemandService demandService;
//
//    @GetMapping("/demands")
//    public Result getAllDemands() {
//        List<Demand> demands = demandService.getAllDemands();
//        return Result.success(demands);
//    }
//}