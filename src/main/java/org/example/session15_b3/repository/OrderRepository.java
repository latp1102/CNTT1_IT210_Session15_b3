package org.example.session15_b3.repository;

import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByUserIdAndStatus(
            Long userId,
            String status,
            Pageable pageable
    );
    Page<Order> findByUserId(
            Long userId,
            Pageable pageable
    );
}
