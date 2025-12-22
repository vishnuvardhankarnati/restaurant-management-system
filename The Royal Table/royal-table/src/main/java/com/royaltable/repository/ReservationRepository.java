package com.royaltable.repository;

import com.royaltable.entity.Reservation;
import com.royaltable.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByTableAndStatus(RestaurantTable table, String status);
}
