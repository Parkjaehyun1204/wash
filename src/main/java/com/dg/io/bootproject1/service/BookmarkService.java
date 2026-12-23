package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.dto.SearchDto;
import com.dg.io.bootproject1.entity.BookmarkEntity;
import com.dg.io.bootproject1.entity.UsersEntity;
import com.dg.io.bootproject1.repository.BookmarkRepository;
import com.dg.io.bootproject1.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// [북마크 추가] 계정별 북마크 조회/등록/해제 (새 파일)
@Service
@RequiredArgsConstructor
public class BookmarkService {
    private final BookmarkRepository bookmarkRepository;
    private final UsersRepository usersRepository;

    @Transactional(readOnly = true)
    public List<SearchDto> getBookmarks(Long userId) {
        UsersEntity user = usersRepository.getReferenceById(userId);
        return bookmarkRepository.findByUserOrderByIdxDesc(user).stream()
                .map(b -> new SearchDto(b.getTitle(), b.getAddress(), b.getMapx(), b.getMapy()))
                .toList();
    }

    @Transactional
    public void addBookmark(Long userId, SearchDto place) {
        UsersEntity user = usersRepository.getReferenceById(userId);
        // 이미 등록한 매장이면 그대로 둔다
        if (bookmarkRepository.existsByUserAndTitleAndAddress(user, place.title(), place.address())) {
            return;
        }
        bookmarkRepository.save(BookmarkEntity.builder()
                .user(user)
                .title(place.title())
                .address(place.address())
                .mapx(place.mapx())
                .mapy(place.mapy())
                .build());
    }

    @Transactional
    public void removeBookmark(Long userId, SearchDto place) {
        UsersEntity user = usersRepository.getReferenceById(userId);
        bookmarkRepository.deleteByUserAndTitleAndAddress(user, place.title(), place.address());
    }
}
