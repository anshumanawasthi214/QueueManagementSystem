package com.queue.management.system.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.queue.management.system.Entities.Token;
import com.queue.management.system.Entities.TokenStatus;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findByOrganizationIdAndStatusOrderByTokenNumberAsc(Long organizationId, TokenStatus status);

    Optional<Token> findTopByOrganizationIdOrderByTokenNumberDesc(Long organizationId);

    Optional<Token> findByCustomerIdAndStatus(Long customerId, TokenStatus status);
}
