package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.AmenitiesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmenitiesRepository extends JpaRepository<AmenitiesEntity,Long> {
}
