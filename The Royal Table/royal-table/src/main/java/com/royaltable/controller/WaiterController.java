package com.royaltable.controller;

import com.royaltable.entity.*;
import com.royaltable.repository.*;
import com.royaltable.service.WaiterService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/waiter")
public class WaiterController {

    @Autowired
    private WaiterService waiterService;

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Autowired
    private ReservationRepository reservationRepo;

    @Autowired
    private MenuItemRepository menuRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private OrderItemRepository orderItemRepo;

    // ---------- REGISTER ----------
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("waiter", new Waiter());
        return "waiter-register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute Waiter waiter) {
        waiterService.register(waiter);
        return "redirect:/waiter/login";
    }

    // ---------- LOGIN ----------
    @GetMapping("/login")
    public String showLoginForm() {
        return "waiter-login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String waiterId,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {

        Waiter waiter = waiterService.login(waiterId, password);
        if (waiter == null) {
            model.addAttribute("error", "Invalid Waiter ID or Password");
            return "waiter-login";
        }
        session.setAttribute("waiter", waiter);
        return "redirect:/waiter/dashboard";
    }

    // ---------- DASHBOARD ----------
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<RestaurantTable> tables = tableRepo.findAll();
        model.addAttribute("tables", tables);
        return "waiter-dashboard";
    }

    // ---------- TABLE DETAILS PAGE ----------
    @GetMapping("/table/{tableNumber}")
    public String tableDetails(@PathVariable Integer tableNumber,
                               Model model) {

        RestaurantTable table = tableRepo.findByTableNumber(tableNumber);

        List<Reservation> reservations =
                reservationRepo.findByTableAndStatus(table, "ACTIVE");

        // existing OPEN order (if any)
        List<Order> openOrders = orderRepo.findByTableAndStatus(table, "OPEN");
        Order order = openOrders.isEmpty() ? null : openOrders.get(0);

        List<OrderItem> orderItems = null;
        Double totalAmount = 0.0;
        if (order != null) {
            orderItems = orderItemRepo.findByOrder(order);
            for (OrderItem oi : orderItems) {
                totalAmount += oi.getPrice();
            }
        }

        List<MenuItem> menuItems = menuRepo.findAll();

        model.addAttribute("table", table);
        model.addAttribute("reservations", reservations);
        model.addAttribute("order", order);
        model.addAttribute("orderItems", orderItems);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("menuItems", menuItems);

        return "waiter-table";
    }

    // ---------- START ORDER ----------
    @PostMapping("/table/{tableNumber}/start-order")
    public String startOrder(@PathVariable Integer tableNumber,
                             HttpSession session) {

        RestaurantTable table = tableRepo.findByTableNumber(tableNumber);
        Waiter waiter = (Waiter) session.getAttribute("waiter");

        if (table != null && waiter != null) {
            waiterService.createOrder(table.getId(), waiter.getId());
        }

        return "redirect:/waiter/table/" + tableNumber;
    }

    // ---------- ADD ITEM ----------
    @PostMapping("/table/{tableNumber}/add-item")
    public String addItem(@PathVariable Integer tableNumber,
                          @RequestParam Long orderId,
                          @RequestParam Long menuItemId,
                          @RequestParam Integer quantity) {

        Order order = orderRepo.findById(orderId).orElse(null);
        MenuItem menuItem = menuRepo.findById(menuItemId).orElse(null);

        if (order != null && menuItem != null && quantity > 0) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setMenuItem(menuItem);
            oi.setQuantity(quantity);
            oi.setPrice(menuItem.getPrice() * quantity);
            orderItemRepo.save(oi);
        }

        return "redirect:/waiter/table/" + tableNumber;
    }

    // ---------- COMPLETE ORDER ----------
    @PostMapping("/table/{tableNumber}/complete")
    public String completeOrder(@PathVariable Integer tableNumber,
                                @RequestParam Long orderId) {

        waiterService.completeOrder(orderId);
        return "redirect:/waiter/dashboard";
    }

    // ---------- CANCEL ORDER ----------
    @PostMapping("/table/{tableNumber}/cancel")
    public String cancelOrder(@PathVariable Integer tableNumber,
                              @RequestParam Long orderId) {

        waiterService.cancelOrder(orderId);
        return "redirect:/waiter/dashboard";
    }
}
