package com.royaltable.service;

import com.royaltable.entity.Admin;
import com.royaltable.entity.Reservation;

public interface AdminService {

    Admin register(Admin admin);

    Admin login(String adminId, String password);

    Reservation bookTable(Reservation reservation, Integer tableNumber);
}
