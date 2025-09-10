package com.queue.management.system.Entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer tokenNumber;

    @Enumerated(EnumType.STRING)
    private TokenStatus status = TokenStatus.WAITING;

    @ManyToAny
    private Customer customer;

    @ManyToAny
    private Organization organization;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDate updatedAt;
}
