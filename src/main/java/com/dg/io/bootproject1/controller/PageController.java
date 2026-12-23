package com.dg.io.bootproject1.controller;

import jakarta.servlet.http.HttpSession; // [북마크 추가]
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

@Controller
public class PageController {
    @GetMapping("/")
    public String home(@SessionAttribute(name = "loginUserId", required = false) Long userId){
        // 이미 로그인했으면(이메일, 네이버 모두) 지도 화면으로 보낸다
        return userId != null ? "redirect:/main" : "home";
    }

    @GetMapping("/main")
    public String main(){
        return "main";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) { // [북마크 수정] session 추가
        session.invalidate(); // [북마크 추가] 로그아웃 시 로그인 정보 삭제
        return "redirect:/";
    }
}
