package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.RateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RateRepository extends JpaRepository<RateEntity, Long> {
    //query method로 rating emum으로 comment 조회
    List<RateEntity> findByRating(RateEntity.Rating rating);

    Optional<RateEntity> findByLaundry_idx(Long laundryIdx);

}
