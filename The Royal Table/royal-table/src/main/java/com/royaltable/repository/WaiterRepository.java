package com.royaltable.repository;

import com.royaltable.entity.Waiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WaiterRepository extends JpaRepository<Waiter, Long> {

    Waiter findByWaiterIdAndPassword(String waiterId, String password);
}
