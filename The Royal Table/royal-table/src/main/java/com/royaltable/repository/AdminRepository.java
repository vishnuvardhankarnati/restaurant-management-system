package com.royaltable.repository;

import com.royaltable.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByAdminIdAndPassword(String adminId, String password);
}
