package com.royaltable.service.impl;

import com.royaltable.entity.Admin;
import com.royaltable.entity.Reservation;
import com.royaltable.entity.RestaurantTable;
import com.royaltable.repository.AdminRepository;
import com.royaltable.repository.ReservationRepository;
import com.royaltable.repository.RestaurantTableRepository;
import com.royaltable.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Autowired
    private ReservationRepository reservationRepo;

    @Override
    public Admin register(Admin admin) {
        return adminRepo.save(admin);
    }

    @Override
    public Admin login(String adminId, String password) {
        return adminRepo.findByAdminIdAndPassword(adminId, password);
    }

    @Override
    public Reservation bookTable(Reservation reservation, Integer tableNumber) {

        // find table
        RestaurantTable table = tableRepo.findByTableNumber(tableNumber);

        // mark table as RESERVED
        table.setStatus("RESERVED");
        tableRepo.save(table);

        // link reservation
        reservation.setTable(table);
        reservation.setStatus("ACTIVE");

        // save reservation
        return reservationRepo.save(reservation);
    }
}
