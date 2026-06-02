package com.gym.gymmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.gymmanagement.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
