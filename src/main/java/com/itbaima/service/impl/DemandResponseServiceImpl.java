//package com.itbaima.service.impl;
//
//import com.itbaima.mapper.DemandResponseMapper;
//import com.itbaima.pojo.DemandResponse;
//import com.itbaima.service.DemandResponseService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//
//@Service
//public class DemandResponseServiceImpl implements DemandResponseService {
//
//    @Autowired
//    private DemandResponseMapper demandResponseMapper;
//
//    @Override
//    public void saveDemandResponse(DemandResponse demandResponse) {
//        demandResponse.setCreatedAt(LocalDateTime.now());
//        demandResponse.setUpdatedAt(LocalDateTime.now());
//        demandResponseMapper.insert(demandResponse);
//    }
//}
