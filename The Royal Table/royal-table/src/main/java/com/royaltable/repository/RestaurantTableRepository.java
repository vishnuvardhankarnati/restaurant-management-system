package com.royaltable.repository;

import com.royaltable.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {

    RestaurantTable findByTableNumber(Integer tableNumber);
}
