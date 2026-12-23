package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.entity.RateEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@Transactional // 테스트마다 롤백되어 DB에 남지 않음
@SpringBootTest
class RateServiceTest {
    @Autowired
    RateService rateService;

    @Test
    void rateTest(){
        var rate = RateEntity.builder()
                .comment("테이블이랑 의자가 있어서 기다리기 편해요")
                .rating(RateEntity.Rating.FOUR)
                .build();


        System.out.println("rate Dto object : " + rateService.saveRate(rate));
    }
    @Test
    void findRateByRatingTest(){
        rateService.findRateByRating(RateEntity.Rating.FOUR);
    }

}