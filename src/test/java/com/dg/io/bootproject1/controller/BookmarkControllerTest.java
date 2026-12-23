package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.service.BookmarkService;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// DB에 연결하지 않는 테스트
class BookmarkControllerTest {
    static final String PLACE = "{\"title\":\"빨래방\",\"address\":\"경산시\"}";

    BookmarkService service = mock(BookmarkService.class);
    MockMvc mvc = MockMvcBuilders.standaloneSetup(new BookmarkController(service)).build();

    MockHttpServletRequestBuilder save(String json) {
        return post("/bookmarks").contentType(MediaType.APPLICATION_JSON).content(json);
    }

    @Test
    void 로그인하지_않으면_401() throws Exception {
        mvc.perform(save(PLACE)).andExpect(status().isUnauthorized());
        verifyNoInteractions(service);
    }

    @Test
    void 잘못된_매장_정보는_400() throws Exception {
        String longTitle = "{\"title\":\"" + "가".repeat(256) + "\",\"address\":\"경산시\"}";
        for (String json : new String[]{"{\"address\":\"경산시\"}", "{\"title\":\" \",\"address\":\"경산시\"}",
                "{\"title\":\"빨래방\"}", longTitle}) {
            mvc.perform(save(json).sessionAttr("loginUserId", 1L)).andExpect(status().isBadRequest());
        }
        verifyNoInteractions(service);
    }

    @Test
    void 동시에_저장해도_성공() throws Exception {
        doThrow(new DataIntegrityViolationException("중복")).doNothing().when(service).addBookmark(eq(1L), any());

        mvc.perform(save(PLACE).sessionAttr("loginUserId", 1L)).andExpect(status().isOk());
        verify(service, times(2)).addBookmark(eq(1L), any());
    }
}
