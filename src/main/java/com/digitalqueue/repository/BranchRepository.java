package com.digitalqueue.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.digitalqueue.entity.Branch;
import com.digitalqueue.entity.BranchType;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findByTalukId(Long talukId);

    List<Branch> findByTalukIdAndType(Long talukId, BranchType type);

    @Query(value = "SELECT b.* FROM branch b " +
            "WHERE b.latitude IS NOT NULL AND b.longitude IS NOT NULL " +
            "ORDER BY (6371 * ACOS(COS(RADIANS(:lat)) * COS(RADIANS(b.latitude)) * " +
            "COS(RADIANS(b.longitude) - RADIANS(:lng)) + " +
            "SIN(RADIANS(:lat)) * SIN(RADIANS(b.latitude)))) " +
            "LIMIT 10", nativeQuery = true)
    List<Branch> findNearest(@Param("lat") double lat, @Param("lng") double lng);
}