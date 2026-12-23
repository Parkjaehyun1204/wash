package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<UsersEntity,Long> {
//    @Query("select count(u) > 0 from UsersEntity u where u.email = :email")
    Optional<UsersEntity> findByEmail(String email); //Optional : null이 들어갔을떄를 대비해서 객체에 담아서 보낸다.

    Optional<UsersEntity> findByEmailAndPassword(String email, String password);

    List<UsersEntity> findByName(String name); //동명이인이 있을 수 있기 때문에 list로 받는다.

    //이름과 가입 경로가(네이버가입,회원가입), 같은 회원 조회
    List<UsersEntity> findByNameAndStatus(String name, UsersEntity.AccountState status);

    //이름이 null이고 생성날짜가 2026-11-20일 이후인 회원 조회
    List<UsersEntity> findByNameIsNullAndCreatedAtAfter(LocalDateTime createdAt);

    @Query("""
SELECT u
FROM UsersEntity u 
WHERE u.name = :name AND u.createdAt >= :createdAt
ORDER BY u.createdAt DESC
""")
    List<UsersEntity> findUsers(@Param("name") String name,@Param("createdAt")LocalDateTime createdAt);
}
