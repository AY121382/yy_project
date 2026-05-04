//package com.itbaima.mapper;
//
//import com.itbaima.pojo.DemandResponse;
//import org.apache.ibatis.annotations.Insert;
//import org.apache.ibatis.annotations.Mapper;
//
//@Mapper
//public interface DemandResponseMapper {
//
//    @Insert("INSERT INTO demand_responses (demand_id, developer_id, solution_outline, test_environment, expected_result, created_at, updated_at) " +
//            "VALUES (#{demandId}, #{developerId}, #{solutionOutline}, #{testEnvironment}, #{expectedResult}, #{createdAt}, #{updatedAt})")
//    void insert(DemandResponse demandResponse);
//}