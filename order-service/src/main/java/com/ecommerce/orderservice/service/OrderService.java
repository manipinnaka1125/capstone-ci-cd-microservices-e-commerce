package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Order placeOrder(Order order) {
        return repository.save(order);
    }

    public Order updateOrder(Long id, Map<String, Object> updates) {
        Optional<Order> optionalOrder = repository.findById(id);
        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();

            // Update quantity
            if (updates.containsKey("quantity")) {
                Object qtyObj = updates.get("quantity");
                int quantity;
                if (qtyObj instanceof Number) {
                    quantity = ((Number) qtyObj).intValue();
                } else {
                    quantity = Integer.parseInt(qtyObj.toString());
                }
                order.setQuantity(quantity);
            }

            // Update totalPrice
            if (updates.containsKey("totalPrice")) {
                Object priceObj = updates.get("totalPrice");
                double totalPrice;
                if (priceObj instanceof Number) {
                    totalPrice = ((Number) priceObj).doubleValue();
                } else {
                    totalPrice = Double.parseDouble(priceObj.toString());
                }
                order.setTotalPrice(totalPrice);
            }

            return repository.save(order);
        }
        return null;
    }

    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}
