package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.component.RestApiClient;
import com.dg.io.bootproject1.dto.SearchDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {

    private final RestApiClient apiClient;

    public SearchService(RestApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Value("${naver.client-Id}")
    private String clientId;

    @Value("${naver.secret}")
    private String clientSecret;

    public List<SearchDto> searchLocal(String query) {
        // .encode() 제거: RestApiClient 내부에서 인코딩하므로 이중 인코딩 방지
        String url = UriComponentsBuilder
                .fromUriString("https://naverapihub.apigw.ntruss.com/search/v1/local")
                .queryParam("query", query.trim())
                .queryParam("display", 5)
                .build()
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-NCP-APIGW-API-KEY-ID", clientId);
        headers.set("X-NCP-APIGW-API-KEY", clientSecret);

        JsonNode jsonNode = apiClient.get(url, headers);
        System.out.println("네이버 검색 원본 응답 = " + jsonNode);

        if (jsonNode == null) {
            return List.of();
        }

        List<SearchDto> results = new ArrayList<>();
        for (JsonNode item : jsonNode.path("items")) {
            String title = item.path("title").asString("").replaceAll("<[^>]*>", "");

            String roadAddress = item.path("roadAddress").asString("");
            String lotAddress = item.path("address").asString("");
            String address = !roadAddress.isBlank() ? roadAddress : lotAddress;

            String mapx = item.path("mapx").asString("");
            String mapy = item.path("mapy").asString("");

            results.add(new SearchDto(title, address, mapx, mapy));
        }

        return results;
    }
}