package com.dg.io.bootproject1.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// [북마크 추가] 계정별 북마크 테이블 (새 파일)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "bookmark",
        // 한 계정이 같은 매장을 두 번 저장하지 못하게 한다 (다른 계정은 저장 가능)
        uniqueConstraints = @UniqueConstraint(name = "uk_bookmark_user_place",
                columnNames = {"users_idx", "title", "address"}))
@Entity
public class BookmarkEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;

    // 북마크 주인. 회원이 삭제되면 북마크도 함께 삭제된다
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "users_idx", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private UsersEntity user;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String address;

    private String mapx;
    private String mapy;

    @Builder
    public BookmarkEntity(UsersEntity user, String title, String address, String mapx, String mapy) {
        this.user = user;
        this.title = title;
        this.address = address;
        this.mapx = mapx;
        this.mapy = mapy;
    }
}
