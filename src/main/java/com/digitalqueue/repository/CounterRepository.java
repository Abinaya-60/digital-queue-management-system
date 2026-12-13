package com.digitalqueue.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalqueue.entity.Counter;
import com.digitalqueue.entity.CounterStatus;

public interface CounterRepository extends JpaRepository<Counter, Long> {

    List<Counter> findByBranchId(Long branchId);

    long countByServiceTypeIdAndStatus(Long serviceTypeId, CounterStatus status);

    Optional<Counter> findByStaffId(Long staffId);
}