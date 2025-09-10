package com.queue.management.system.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.queue.management.system.Entities.Customer;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByPhoneNumberAndOrganizationId(String phoneNumber, Long orgId);
}