package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.UsersEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;
@Transactional // 테스트마다 롤백되어 DB에 남지 않음
@SpringBootTest
class UsersRepositoryTest {
    @Autowired
    UsersRepository usersRepository;

    @Test
    void saveTest(){
        UsersEntity entity = UsersEntity.builder().email("save-test@test.local").password("12345678").build();
        usersRepository.save(entity);
    }
    @Test
    void findByTest(){
        usersRepository.findByNameAndStatus("김빨래", UsersEntity.AccountState.NAVER);
    }
    // 특정 회원을 찾고 creatdAt,updatedAt을 현재시간으로 바꾸고 싶다.
    @Test
    //(LocalDateTime.now().minusDays(1));
    void updateTestdate(){
        usersRepository.findById(1L).ifPresent(user->{
            user.setCreatedAt(LocalDateTime.now().minusDays(1));
        });
    }
    @Test
    void findByNameIsNullAndTest(){
        String dateStr = "2026-11-01 12:30:00";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        var tmpDate = LocalDateTime.parse(dateStr,formatter);
        var users = usersRepository.findByNameIsNullAndCreatedAtAfter(tmpDate); //클라이언트로 넘길때는 다시 타입변환을 해야함
        users.forEach(System.out::println);
    }
    @Test
    void deleteById(){
        // 기존 회원 대신 테스트에서 만든 회원을 삭제
        var user = usersRepository.saveAndFlush(
                UsersEntity.builder().email("delete-test@test.local").password("12345678").build());
        usersRepository.deleteById(user.getUser_idx());
        usersRepository.flush();
        assertTrue(usersRepository.findByEmail("delete-test@test.local").isEmpty());
    }


    @Test
    void jpqlTest(){
        String dateStr = "2026-11-01 12:30:00";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        var tmpDate = LocalDateTime.parse(dateStr,formatter);
        var users = usersRepository.findUsers("김빨래",tmpDate);
        users.forEach(System.out::println);
    }


}