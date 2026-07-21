package com.example.inventory;

import com.example.inventory.model.Item;
import com.example.inventory.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final ItemRepository itemRepository;

    public DataSeeder(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void run(String... args) {
        if (itemRepository.count() > 0) {
            log.info("Database already contains items — skipping seed.");
            return;
        }

        log.info("Seeding inventory items...");

        List<Item> items = List.of(
                new Item("Wireless Keyboard", 45),
                new Item("27\" 4K Monitor", 12),
                new Item("USB-C Hub 7-in-1", 78),
                new Item("Ergonomic Mouse", 63),
                new Item("Mechanical Keyboard (Blue)", 31),
                new Item("Laptop Stand Aluminum", 54),
                new Item("Webcam 1080p", 22),
                new Item("Noise-Cancelling Headphones", 17),
                new Item("External SSD 1TB", 38),
                new Item("Desk Lamp LED", 89),
                new Item("Cable Management Kit", 115),
                new Item("Monitor Arm (Gas Spring)", 9),
                new Item("Standing Desk Converter", 6),
                new Item("USB Microphone", 28),
                new Item("Thunderbolt 4 Cable 2m", 41)
        );

        itemRepository.saveAll(items);
        log.info("Seeded {} inventory items.", items.size());
    }
}
