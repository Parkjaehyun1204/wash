package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.AmenitiesEntity;
import com.dg.io.bootproject1.entity.LaundryEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class AmenitiesRepositoryTest {
    @Autowired
    AmenitiesRepository amenitiesRepository;
    @Autowired
    LaundryRepository laundryRepository;

    @Transactional // 테스트가 끝나면 롤백되어 DB에 남지 않음
    @Test
    void saveTest(){
        var laundry = laundryRepository.save(LaundryEntity.builder().name("테스트 빨래방").build());
        var saved = amenitiesRepository.save(AmenitiesEntity.builder()
                .laundry(laundry).wifi(true).loungetable(true).build());

        assertNotNull(saved.getId());
        assertTrue(saved.isLoungetable());
    }

}
