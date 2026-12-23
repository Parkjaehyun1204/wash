package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.dto.NaverMeDto;
import com.dg.io.bootproject1.service.NaverLoginService;
import com.dg.io.bootproject1.service.UserSignupService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.security.SecureRandom;
import java.util.Base64;
@Controller
public class NaverLoginController {
    private final NaverLoginService loginService;
    private final UserSignupService userSignupService;

    public NaverLoginController(NaverLoginService loginService, UserSignupService userSignupService){
        this.loginService = loginService;
        this.userSignupService = userSignupService;
    }

    @GetMapping("/naver/login")
    public String login(HttpSession session){

        //랜덤으로 생성하는 state 코드입니다.
        byte[] bytes = new byte[32];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(bytes);
        String state = Base64.getUrlEncoder().encodeToString(bytes);
//        String state = Arrays.toString(bytes);

        session.setAttribute("naverState", state); //callback으로 왔을때 state값을 비교하기 위해 세션에 정보를 넘겨둠(3분)

        // 접속한 주소(localhost, 맥북 IP 등)로 돌아오게 한다. 네이버 개발자센터에 등록된 주소만 허용된다
        String redirectUri = ServletUriComponentsBuilder.fromCurrentContextPath().path("/naver/callback").toUriString();
        return "redirect:" + loginService.getLoginurl(state, redirectUri);
    }
    @GetMapping("/naver/callback")
    public String callback(@RequestParam(required = false) String code, //위의 session에 저장되어있는 state와 같은지 확인해 볼 필요가 있음
                           @RequestParam String state,
                           @RequestParam(required = false) String error,
                           HttpServletRequest request){      //spring에서 제공하는 컴포넌트,클라이언트의 요청을 쥐고 있는 클래스
                                                             //session을 받아오기 위해서 사용(외부서버에서 받아오는방법)

        System.out.println("callback========="+state);

        if (error != null){
            return "redirect:/";
        }
        HttpSession session = request.getSession();
        String savedState = (String) session.getAttribute("naverState");
        if(savedState != null && savedState.equals(state)){
           String token = loginService.getAccessToken(code,state);
            System.out.println("==========Token Info===========");
            System.out.println(token);

            if (token != null){
                NaverMeDto meDto = loginService.getUserInfoByNaver(token);
                // [북마크 추가] 이메일이 없으면 계정을 구분할 수 없으므로 로그인 중단
                if (meDto.email() == null || meDto.email().isBlank()) {
                    return "redirect:/";
                }
                userSignupService.addNaverUser(meDto);
                // [북마크 추가] 이메일 로그인과 같은 방식으로 회원 번호를 세션에 저장
                Long userId = userSignupService.findUserIdByEmail(meDto.email()).orElseThrow();
                request.changeSessionId();
                session.setAttribute("loginUserId", userId);
                session.setAttribute("naverUser",meDto); //session에 저장
                return "redirect:/main";
            }
        }
        return "redirect:/";

    }
    @GetMapping("/naver/me")
    @ResponseBody //rest controller가 아니어도 Json형식으로 return 할 수 있게 해준다(spring 제공)
    public NaverMeDto me(HttpSession session){ //우리가 호출하는 session은 이거 쓰면 된다.
        NaverMeDto meDto = (NaverMeDto) session.getAttribute("naverUser");
        return meDto;

    }

}
