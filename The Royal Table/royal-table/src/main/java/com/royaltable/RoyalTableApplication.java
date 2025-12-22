package com.royaltable;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.royaltable.entity.MenuItem;
import com.royaltable.entity.RestaurantTable;
import com.royaltable.repository.MenuItemRepository;
import com.royaltable.repository.RestaurantTableRepository;

@SpringBootApplication
public class RoyalTableApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoyalTableApplication.class, args);
    }

    @Bean
    public CommandLineRunner dataLoader(RestaurantTableRepository tableRepo,
                                        MenuItemRepository menuRepo) {
        return args -> {

            // Create Tables 1–6
            for (int i = 1; i <= 6; i++) {
                if (tableRepo.findByTableNumber(i) == null) {
                    RestaurantTable t = new RestaurantTable();
                    t.setTableNumber(i);
                    t.setStatus("VACANT");
                    tableRepo.save(t);
                }
            }

            // Insert Menu Items (only once)
            if (menuRepo.count() == 0) {

                // VEG STARTERS
                menuRepo.save(new MenuItem(null, "Veg Manchurian", "VEG", "STARTER", 150.0));
                menuRepo.save(new MenuItem(null, "Paneer 65", "VEG", "STARTER", 180.0));

                // VEG MAIN
                menuRepo.save(new MenuItem(null, "Veg Biryani", "VEG", "MAIN", 220.0));
                menuRepo.save(new MenuItem(null, "Paneer Butter Masala", "VEG", "MAIN", 200.0));

                // DESSERTS
                menuRepo.save(new MenuItem(null, "Gulab Jamun", "VEG", "DESSERT", 90.0));
                menuRepo.save(new MenuItem(null, "Ice Cream", "VEG", "DESSERT", 80.0));

                // NON-VEG STARTERS
                menuRepo.save(new MenuItem(null, "Chicken 65", "NONVEG", "STARTER", 220.0));
                menuRepo.save(new MenuItem(null, "Chilli Chicken", "NONVEG", "STARTER", 250.0));

                // NON-VEG MAIN
                menuRepo.save(new MenuItem(null, "Chicken Biryani", "NONVEG", "MAIN", 280.0));
                menuRepo.save(new MenuItem(null, "Mutton Biryani", "NONVEG", "MAIN", 330.0));
            }

            System.out.println("✔ Tables (1–6) and default menu loaded!");
        };
    }
}