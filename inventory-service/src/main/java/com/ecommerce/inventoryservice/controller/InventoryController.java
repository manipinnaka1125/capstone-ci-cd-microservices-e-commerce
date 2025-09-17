package com.ecommerce.inventoryservice.controller;

import com.ecommerce.inventoryservice.model.Inventory;
import com.ecommerce.inventoryservice.service.InventoryService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@CrossOrigin
public class InventoryController {
    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/check/{productId}/{quantity}")
    public String checkStock(@PathVariable Long productId, @PathVariable int quantity) {
        boolean available = service.isInStock(productId, quantity);
        return available ? "In Stock" : "Out of Stock";
    }

    @PostMapping("/add")
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return service.addInventory(inventory);
    }
    @GetMapping("/all")
    public List<Inventory> getAllInventory() {
        return service.getAllInventory();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteInventory(@PathVariable Long id) {
        service.deleteInventory(id);
        return "Inventory deleted successfully!";
    }

    @PutMapping("/update/{productId}/{quantity}")
    public String updateStock(@PathVariable Long productId, @PathVariable int quantity) {
        Inventory updated = service.updateStock(productId, quantity);
        if (updated != null) {
            return "Stock updated! Remaining quantity: " + updated.getQuantity();
        }
        return "Product not found in inventory!";
    }
}
