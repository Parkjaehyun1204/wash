package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.service.NaverLoginService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

// DB와 네이버에 연결하지 않는 테스트
class NaverLoginControllerTest {

    @Test
    void 접속한_주소로_돌아온다() throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(
                new NaverLoginController(new NaverLoginService(null), null)).build();

        for (String host : new String[]{"http://localhost:8080", "http://192.168.0.10:8080"}) {
            mvc.perform(get(host + "/naver/login"))
                    .andExpect(header().string("Location", containsString("&redirect_uri=" + host + "/naver/callback&")));
        }
    }
}
