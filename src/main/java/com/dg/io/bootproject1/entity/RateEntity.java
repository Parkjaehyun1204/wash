package com.dg.io.bootproject1.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Slf4j
@NoArgsConstructor //빈생성자
@Getter @Setter @ToString
@Table(name = "rate")
@EntityListeners(AuditingEntityListener.class)
@Entity
public class RateEntity {

    public enum Rating{
        NONE,ONE,TWO,THREE,FOUR,FIVE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long RateId;

    private String comment;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rating rating;
    @CreatedDate
    @Column(updatable = false) //createAt은 변경하면안됨
    private LocalDateTime createAt;
    @LastModifiedDate
    private LocalDateTime updateAt;
//userIdx
    @JoinColumn(name = "users_idx")
    @ManyToOne(fetch = FetchType.LAZY)
    private UsersEntity users;
    //private UsersEntity user;
    //LuandryIdx
    @JoinColumn(name = "Laundry_idx")
    @ManyToOne(fetch = FetchType.LAZY)
    private LaundryEntity laundry;



    @Builder
    public RateEntity(String comment, Rating rating, LaundryEntity laundry){
        this.comment = comment;
        this.rating = rating != null ? rating : Rating.NONE;
        this.laundry = laundry;
    }
}
