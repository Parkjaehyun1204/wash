package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.dto.NaverMeDto;
import com.dg.io.bootproject1.dto.UsersDto;
import com.dg.io.bootproject1.entity.UsersEntity;
import com.dg.io.bootproject1.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional; // [북마크 추가]
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserSignupService {

    private final UsersRepository usersRepository;

    @Transactional
    public boolean checkEmail(String email){

        var entity = usersRepository.findByEmail(email);
        if (entity.isPresent()) {return false;} //이메일이 겹치면 false 반환
        else return true;
    }
    @Transactional
    public boolean checkAccount(String email,String password){
        return usersRepository.findByEmailAndPassword(email, password).isPresent();
    }

    // [북마크 추가] 로그인한 회원의 번호(user_idx) 조회 - 이메일 로그인용
    @Transactional(readOnly = true)
    public Optional<Long> findUserId(String email, String password){
        return usersRepository.findByEmailAndPassword(email, password).map(UsersEntity::getUser_idx);
    }

    // [북마크 추가] 로그인한 회원의 번호(user_idx) 조회 - 네이버 로그인용
    @Transactional(readOnly = true)
    public Optional<Long> findUserIdByEmail(String email){
        return usersRepository.findByEmail(email).map(UsersEntity::getUser_idx);
    }

    @Transactional
    public boolean signUpUsers(UsersDto dto){
        UsersEntity saved = usersRepository.save(
                UsersEntity.builder()
                        .email(dto.email())
                        .nickname(dto.nickname())
                        .name(dto.nickname())
                        .password(dto.password())
                        .status(UsersEntity.AccountState.REGISTERED)
                        .build()
        );
        return saved.getUser_idx() != null;
    }
    @Transactional
    public boolean addNaverUser(NaverMeDto dto) {
        if (usersRepository.findByEmail(dto.email()).isPresent()) {
            return false;
        }

        UsersEntity saved = usersRepository.save(
                UsersEntity.builder()
                        .name(dto.name())
                        .nickname(dto.nickname())
                        .email(dto.email())
                        .password(UUID.randomUUID().toString())
                        .status(UsersEntity.AccountState.NAVER)
                        .build());
        return saved.getUser_idx() != null;
    }
}
