package com.digitalqueue.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalqueue.entity.ServiceType;

public interface ServiceTypeRepository extends JpaRepository<ServiceType, Long> {

    List<ServiceType> findByBranchId(Long branchId);
}