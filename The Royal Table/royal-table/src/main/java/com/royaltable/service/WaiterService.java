package com.royaltable.service;

import com.royaltable.entity.Order;
import com.royaltable.entity.Waiter;

public interface WaiterService {

    // Waiter registration
    Waiter register(Waiter waiter);

    // Waiter login
    Waiter login(String waiterId, String password);

    // Create a new order for a table
    Order createOrder(Long tableId, Long waiterId);

    // Complete bill → close order → table becomes VACANT
    void completeOrder(Long orderId);

    // Cancel an order → table becomes VACANT
    void cancelOrder(Long orderId);
}
