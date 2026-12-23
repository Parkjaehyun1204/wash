package com.dg.io.bootproject1.controller;

import jakarta.servlet.http.HttpSession; // [북마크 추가]
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {
    @GetMapping("/")
    public String home(){
        return "home";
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
