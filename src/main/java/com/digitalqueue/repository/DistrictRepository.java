package com.digitalqueue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalqueue.entity.District;

public interface DistrictRepository extends JpaRepository<District, Long> {
}