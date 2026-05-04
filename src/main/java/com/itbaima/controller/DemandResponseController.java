//package com.itbaima.controller;
//
//import com.itbaima.pojo.DemandResponse;
//import com.itbaima.pojo.Result;
//import com.itbaima.service.DemandResponseService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class DemandResponseController {
//
//    @Autowired
//    private DemandResponseService demandResponseService;
//
//    @PostMapping("/demandResponses")
//    public Result respondToDemand(@RequestBody DemandResponse demandResponse) {
//        demandResponseService.saveDemandResponse(demandResponse);
//        return Result.success("需求回应成功");
//    }
//}