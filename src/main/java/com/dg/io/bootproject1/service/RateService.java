package com.dg.io.bootproject1.service;

import com.dg.io.bootproject1.entity.RateEntity;
import com.dg.io.bootproject1.repository.RateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor //생성자 주입을 받기위해 필요함
@Service
public class RateService {

    private final RateRepository rateRepository; //RequiredArgsConstructor 사용하여 이렇게 쓸 수 있음

    public void findRateByRating(RateEntity.Rating rating){
        rateRepository.findByRating(rating).forEach(System.out::println);
    }
    public RateDto saveRate(RateEntity rate){
        var savedRate = rateRepository.save(rate);
        return new RateDto(rate.getRateId(),rate.getComment(),rate.getRating());
    }
    public record RateDto(Long id, String comment, RateEntity.Rating rating){} //service에서만 활용되면 여기 두고 다른 패키지에서 사용되면 빼기
}
