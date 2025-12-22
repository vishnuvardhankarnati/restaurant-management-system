package com.royaltable.service.impl;

import com.royaltable.entity.Order;
import com.royaltable.entity.RestaurantTable;
import com.royaltable.entity.Waiter;
import com.royaltable.repository.OrderRepository;
import com.royaltable.repository.RestaurantTableRepository;
import com.royaltable.repository.WaiterRepository;
import com.royaltable.service.WaiterService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WaiterServiceImpl implements WaiterService {

    @Autowired
    private WaiterRepository waiterRepo;

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Override
    public Waiter register(Waiter waiter) {
        return waiterRepo.save(waiter);
    }

    @Override
    public Waiter login(String waiterId, String password) {
        return waiterRepo.findByWaiterIdAndPassword(waiterId, password);
    }

    @Override
    public Order createOrder(Long tableId, Long waiterId) {

        RestaurantTable table = tableRepo.findById(tableId).orElse(null);
        Waiter waiter = waiterRepo.findById(waiterId).orElse(null);

        if (table == null || waiter == null) return null;

        // table becomes OCCUPIED
        table.setStatus("OCCUPIED");
        tableRepo.save(table);

        Order order = new Order();
        order.setTable(table);
        order.setWaiter(waiter);
        order.setStatus("OPEN");

        return orderRepo.save(order);
    }

    @Override
    public void completeOrder(Long orderId) {
        Order order = orderRepo.findById(orderId).orElse(null);
        if (order == null) return;

        order.setStatus("COMPLETED");
        orderRepo.save(order);

        // table becomes VACANT
        RestaurantTable table = order.getTable();
        table.setStatus("VACANT");
        tableRepo.save(table);
    }

    @Override
    public void cancelOrder(Long orderId) {
        Order order = orderRepo.findById(orderId).orElse(null);
        if (order == null) return;

        order.setStatus("CANCELLED");
        orderRepo.save(order);

        // table becomes VACANT
        RestaurantTable table = order.getTable();
        table.setStatus("VACANT");
        tableRepo.save(table);
    }
}
