package org.example.session15_b3.service;

import org.example.session15_b3.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    private final List<String> ALLOWED_SORT_FIELDS = List.of("createdAt", "totalAmount");
    public Page<Order> getOrderHistory(Long userId, Integer page, Integer size, String status, String sortBy, String direction) {
        if (page == null || page < 0) {
            page = 0;
        }
        if (size == null || size <= 0) {
            size = 10;
        }
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "createdAt"; // default
        }
        Sort sort = direction != null && direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Order> result;
        if (status != null && !status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        } else {
            result = orderRepository.findByUserId(userId, pageable);
        }
        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort
            );
            result = (status != null && !status.equals("ALL")) ? orderRepository.findByUserIdAndStatus(userId, status, pageable) : orderRepository.findByUserId(userId, pageable);
        }
        return result;
    }
}
