package com.dg.io.bootproject1.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
@Table(name = "users")
@Entity
public class UsersEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_idx;

    private String name;

    private String nickname;

    @Column(nullable = false,unique = true)
    private String email;   //unique,not null

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountState status = AccountState.NAVER;      //not null ,default: NAVER

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updateAt;
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,orphanRemoval = true)
    private List<RateEntity> rate;

    public void addLaundryRate(RateEntity rateEntity){
        this.rate.add(rateEntity);
        rateEntity.setUsers(this);
    }
    public void removeLaundryRate(RateEntity rateEntity){
        this.rate.remove(rateEntity);
        rateEntity.setUsers(null);
    }

    @Builder
    public UsersEntity(String name,String nickname,String email,String password,AccountState status){
        this.name = name;
        this.nickname = nickname;
        this.email = email;
        this.password = password;
        this.status = status != null ? status : AccountState.NAVER;

    }

    public enum AccountState{
        NAVER,
        REGISTERED
    }


    @ElementCollection
    @CollectionTable(name = "user_address", joinColumns = @JoinColumn(name = "user_idx"))
    Set<Address> addresses;

    @Embeddable
    public record Address(String city, String zipcode){
    }
}
