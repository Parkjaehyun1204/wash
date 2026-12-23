package com.dg.io.bootproject1.repository;

import com.dg.io.bootproject1.entity.LaundryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LaundryRepository extends JpaRepository<LaundryEntity, Long> {

}
