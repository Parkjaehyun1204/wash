package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.BookmarkEntity;
import com.dg.io.bootproject1.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// [북마크 추가] 모든 조회/삭제 조건에 회원(user)이 들어간다 (새 파일)
public interface BookmarkRepository extends JpaRepository<BookmarkEntity, Long> {
    List<BookmarkEntity> findByUserOrderByIdxDesc(UsersEntity user);

    boolean existsByUserAndTitleAndAddress(UsersEntity user, String title, String address);

    void deleteByUserAndTitleAndAddress(UsersEntity user, String title, String address);
}
