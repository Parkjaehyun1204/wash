package com.dg.io.bootproject1.controller;

import com.dg.io.bootproject1.dto.SearchDto;
import com.dg.io.bootproject1.service.BookmarkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// [북마크 추가] 북마크 API (새 파일)
// 회원 번호는 화면에서 받지 않고 세션에서만 꺼내므로 다른 계정의 북마크에 접근할 수 없다
@RestController
@RequestMapping("/bookmarks")
@RequiredArgsConstructor
public class BookmarkController {
    private final BookmarkService bookmarkService;

    // 내 북마크 목록
    @GetMapping
    public List<SearchDto> list(@SessionAttribute(name = "loginUserId", required = false) Long userId) {
        return bookmarkService.getBookmarks(requireLogin(userId));
    }

    // 북마크 등록
    @PostMapping
    public void add(@SessionAttribute(name = "loginUserId", required = false) Long userId,
                    @Valid @RequestBody SearchDto place) {
        requireLogin(userId);
        try {
            bookmarkService.addBookmark(userId, place);
        } catch (DataIntegrityViolationException e) {
            // 다른 기기에서 동시에 저장한 경우. 다시 부르면 이미 있는 매장이라 그대로 끝난다
            bookmarkService.addBookmark(userId, place);
        }
    }

    // 북마크 해제
    @DeleteMapping
    public void remove(@SessionAttribute(name = "loginUserId", required = false) Long userId,
                       @Valid @RequestBody SearchDto place) {
        bookmarkService.removeBookmark(requireLogin(userId), place);
    }

    // 로그인하지 않았으면 401 응답
    private Long requireLogin(Long userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        return userId;
    }
}
