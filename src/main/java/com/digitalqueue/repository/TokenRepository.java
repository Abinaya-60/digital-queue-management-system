package com.digitalqueue.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalqueue.entity.Token;
import com.digitalqueue.entity.TokenStatus;

public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Token> findByServiceTypeIdAndStatusOrderByCreatedAtAsc(Long serviceTypeId, TokenStatus status);

    long countByServiceTypeIdAndStatus(Long serviceTypeId, TokenStatus status);

    long countByServiceTypeIdAndCreatedAtBetween(Long serviceTypeId, LocalDateTime start, LocalDateTime end);

    List<Token> findByStatusAndCalledAtBefore(TokenStatus status, LocalDateTime time);
}