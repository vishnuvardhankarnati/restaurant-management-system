package com.royaltable.repository;

import com.royaltable.entity.Order;
import com.royaltable.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByTableAndStatus(RestaurantTable table, String status);
}
