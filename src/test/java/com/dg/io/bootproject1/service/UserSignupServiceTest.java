package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.dto.UsersDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserSignupServiceTest {

    @Autowired
    UserSignupService signupService;

    @Test
    void existTest() {
        var tmpUser = signupService.checkEmail("wash@gmail.com");
        if (tmpUser) System.out.println("true");
        else System.out.println("false");
    }

}