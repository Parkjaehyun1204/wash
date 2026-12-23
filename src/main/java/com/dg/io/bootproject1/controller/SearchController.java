package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.dto.SearchDto;
import com.dg.io.bootproject1.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/naver")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

//    @GetMapping("/search")
//    public List<SearchDto> search(@RequestParam(defaultValue = "빨래방") String query) {
//        return searchService.searchLocal(query);
//    }

    @GetMapping("/search")
    public List<SearchDto> search(@RequestParam(required = false) String query) {
        String baseQuery = (query == null || query.isBlank()) ? "" : query.trim() + " ";
        List<String> keywords = List.of("빨래방", "셀프빨래방", "코인세탁소");

        return keywords.stream()
                .flatMap(keyword -> searchService.searchLocal(baseQuery + keyword).stream())
                .distinct()
                .toList();
    }
}
