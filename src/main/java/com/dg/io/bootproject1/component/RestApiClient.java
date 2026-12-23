package com.dg.io.bootproject1.component;


import org.springframework.http.*;
import org.springframework.stereotype.Component;

import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;

@Component
public class RestApiClient {
    private final RestTemplate restTemplate = new RestTemplate();

    public JsonNode get(String url, HttpHeaders headers){
        HttpEntity<Void> entity = new HttpEntity<>(headers); //body가 없는것
        ResponseEntity<JsonNode> res = //Http 상태와 Body정보를 받을때 씀 엔티티
                restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class);

        System.out.println("=========RestApiClient :: Get==========");
        System.out.println(res.getStatusCode());
        System.out.println(res.getHeaders());
        System.out.println("=======================================");

        return res.getBody();
    }
}

