package com.project.mylittlewarehouse.repository;

import com.project.mylittlewarehouse.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
