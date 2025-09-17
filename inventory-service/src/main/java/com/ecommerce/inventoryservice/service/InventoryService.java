package com.ecommerce.inventoryservice.service;

import com.ecommerce.inventoryservice.model.Inventory;
import com.ecommerce.inventoryservice.repository.InventoryRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public boolean isInStock(Long productId, int quantity) {
        Inventory inventory = repository.findByProductId(productId);
        return inventory != null && inventory.getQuantity() >= quantity;
    }

    public Inventory updateStock(Long productId, int quantity) {
        Inventory inventory = repository.findByProductId(productId);
        if (inventory != null) {
            inventory.setQuantity(inventory.getQuantity() - quantity);
            return repository.save(inventory);
        }
        return null;
    }
    public List<Inventory> getAllInventory() {
        return repository.findAll();
    }

    public void deleteInventory(Long id) {
        repository.deleteById(id);
    }

    public Inventory addInventory(Inventory inventory) {
        return repository.save(inventory);
    }
}
