package com.digitalqueue.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalqueue.entity.Taluk;

public interface TalukRepository extends JpaRepository<Taluk, Long> {

    List<Taluk> findByDistrictId(Long districtId);
}