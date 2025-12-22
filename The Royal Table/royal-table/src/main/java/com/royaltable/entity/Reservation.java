package com.royaltable.entity;

import jakarta.persistence.*;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String reservationDate;  // simple: "2025-12-10"
    private String reservationTime;  // "19:30"

    private String mobile;
    private Integer numPersons;

    // ACTIVE / COMPLETED / CANCELLED
    private String status;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private RestaurantTable table;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getReservationDate() { return reservationDate; }
    public void setReservationDate(String reservationDate) { this.reservationDate = reservationDate; }

    public String getReservationTime() { return reservationTime; }
    public void setReservationTime(String reservationTime) { this.reservationTime = reservationTime; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public Integer getNumPersons() { return numPersons; }
    public void setNumPersons(Integer numPersons) { this.numPersons = numPersons; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public RestaurantTable getTable() { return table; }
    public void setTable(RestaurantTable table) { this.table = table; }
}
