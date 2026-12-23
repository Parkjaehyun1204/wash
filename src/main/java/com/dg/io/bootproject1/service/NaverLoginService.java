package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.component.RestApiClient;
import com.dg.io.bootproject1.dto.NaverMeDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;

@Service
public class NaverLoginService {

    @Value("${naver.dev-client-id}")
    private String clientId;
    @Value("${naver.dev-client-secret}")
    private String clientSecret;
    @Value("${naver.redirect-url}")
    private String redirectUri;


    private  final RestApiClient apiClient;
    public NaverLoginService(RestApiClient apiClient){this.apiClient = apiClient;}

    public String getLoginurl(String state){
        String url = "https://nid.naver.com/oauth2.0/authorize"
                + "?response_type=code"
                + "&client_id=" + clientId
                + "&redirect_uri=" + redirectUri
                + "&state=" + state;
        System.out.println("login url = " + url);
        return url;
    }
    public String getAccessToken(String code, String state){ //토큰발급
        String url = "https://nid.naver.com/oauth2.0/token"
                + "?grant_type=authorization_code"
                + "&client_id=" + clientId
                + "&client_secret=" + clientSecret
                + "&code=" + code
                + "&state=" + state;
        JsonNode result = apiClient.get(url, new HttpHeaders());
        System.out.println("===================== GET Access Func ===================== ");
        System.out.println("Token = "+ result);
        return result.path("access_token").asString();
    }

    public NaverMeDto getUserInfoByNaver(String naverToken){
        String url = "https://openapi.naver.com/v1/nid/me";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + naverToken);

        JsonNode result = apiClient.get(url, headers);
        JsonNode res =  result.path("response");
        return new NaverMeDto(res.path("name").asString(),
                res.path("nickname").asString(),
                res.path("email").asString());
    }

}









