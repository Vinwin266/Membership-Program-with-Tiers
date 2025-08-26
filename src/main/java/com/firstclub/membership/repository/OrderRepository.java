package com.firstclub.membership.repository;

import com.firstclub.membership.model.OrderRecord;
import com.firstclub.membership.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<OrderRecord, Long> {
    List<OrderRecord> findByUserAndOrderDateAfter(User user, LocalDate from);
}
