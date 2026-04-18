package com.learn.open_api_lab.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import com.learn.open_api_lab.dto.Order;
import com.learn.open_api_lab.api.OrderApi;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class OrderController implements OrderApi{

    @Override
    public ResponseEntity<List<Order>> getOrders(){
        List<Order> orders = new ArrayList<Order>();

        for(int i=0; i<10; i++){
            Order order = new Order(i + 1, "Order name" + i);
            orders.add(order);
        }
        return ResponseEntity.ok(orders);
    }

    @Override
    public ResponseEntity<Order> getOrderById(Integer orderId){
        Order order = new Order(orderId, "Order name " + orderId);

        return ResponseEntity.ok(order);
    }

    @Override
    public ResponseEntity<Void> createOrder(Order order){
        if(order.getId() == 5){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok().build();
    }
}
