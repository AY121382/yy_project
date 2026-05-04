package com.itbaima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

//@SpringBootTest
class SpringbootWebPracticeApplicationTests {

////    @Test
////    void contextLoads() {
////    }
//    @Test
//    public void testUuid(){
//        for(int i=0;i<1000;i++){
//            String uuid = UUID.randomUUID().toString();
//            System.out.println(uuid);
//        }
//    }
//
//    //生成JWT
//    @Test
//    public void testGenJwt(){
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("id",1);
//        claims.put("name","Tom");
//
//        String jwt = Jwts.builder()
//                .setClaims(claims)//设置自定义内容（载荷）
//                .signWith(SignatureAlgorithm.HS256, "itbaima")//签名算法
//                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))//设置有效期为1个小时
//                .compact();
//        System.out.println(jwt);
//    }
//
//    @Test
//    public void testParseJwt(){
//        Claims claims = Jwts.parser()
//                .setSigningKey("itbaima ")
//                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoiVG9tIiwiaWQiOjEsImV4cCI6MTczNTY5NDQ2Mn0.hTNS9JBSE8H1DzeJouTaMwKr0eCOCatjuZ8zR1-J7N4")
//                .getBody();
//
//        System.out.println(claims);
//    }



}
