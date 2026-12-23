package com.dg.io.bootproject1.controller;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// DB에 연결하지 않는 테스트
class PageControllerTest {
    MockMvc mvc = MockMvcBuilders.standaloneSetup(new PageController()).build();

    @Test
    void 로그인_전에는_로그인_화면() throws Exception {
        mvc.perform(get("/")).andExpect(view().name("home"));
    }

    @Test
    void 로그인했으면_지도로_이동() throws Exception {
        mvc.perform(get("/").sessionAttr("loginUserId", 1L)).andExpect(redirectedUrl("/main"));
    }
}
