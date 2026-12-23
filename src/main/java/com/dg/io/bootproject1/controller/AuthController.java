package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.dto.UsersDto;
import com.dg.io.bootproject1.service.UserSignupService;
import jakarta.servlet.http.HttpServletRequest; // [북마크 추가]
import jakarta.servlet.http.HttpSession; // [북마크 추가]
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional; // [북마크 추가]

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final UserSignupService signupService;

    @PostMapping("/signup")
    public Map<?,?> createSignup(@RequestBody UsersDto dto){

        boolean result = signupService.checkEmail(dto.email());
        if (!result){
            return Map.of("success",false,
                    "message","이미 가입된 이메일입니다.");
        }
        else {
            boolean signup = signupService.signUpUsers(dto);
            if (!signup) {
                return Map.of("success", false,
                        "message", "오류가 발생했습니다.");
            }
            System.out.println("회원가입 성공 email : " + dto.email() + ", nickname : " + dto.nickname() +
                    ", password : " + dto.password());
            return Map.of("redirect", "/");
        }
    }
    @PostMapping("/login")
    public Map<?,?> login(@RequestBody UsersDto dto, HttpServletRequest request){ // [북마크 수정] 세션 사용을 위해 request 추가
        // [북마크 수정] 성공 여부(boolean) 대신 회원 번호를 받아온다
        Optional<Long> userId = signupService.findUserId(dto.email(), dto.password());
        if(userId.isEmpty()){ //겹치는게 없으면 -로그인 실패
            System.out.println("로그인 실패");
            return Map.of("success",false,"message","존재하지 않는 계정입니다.");
        }
        else{
            System.out.println("로그인 성공 "+dto.nickname()+"님 환영합니다.");
            // [북마크 추가] 누가 로그인했는지 세션에 저장 (북마크를 계정별로 구분하는 기준)
            HttpSession session = request.getSession();
            request.changeSessionId(); // 로그인 시 세션 ID 교체 (세션 고정 공격 방지)
            session.removeAttribute("naverUser"); // 이전 네이버 로그인 정보 제거
            session.setAttribute("loginUserId", userId.get());
            return Map.of("success", true, "redirect","/main");
        }
//        System.out.println("회원가입 성공 email : "+dto.email()+
//                ", password : "+ dto.password());
//        return Map.of("redirect","/main");
    }
}
