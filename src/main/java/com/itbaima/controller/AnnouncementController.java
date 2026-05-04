//package com.itbaima.controller;
//
//import com.itbaima.pojo.Announcement;
//import com.itbaima.pojo.Result;
//import com.itbaima.service.AnnouncementService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//public class AnnouncementController {
//
//    @Autowired
//    private AnnouncementService announcementService;
//
//    @GetMapping("/announcements")
//    public Result getAllAnnouncements() {
//        List<Announcement> announcements = announcementService.getAllAnnouncements();
//        return Result.success(announcements);
//    }
//}