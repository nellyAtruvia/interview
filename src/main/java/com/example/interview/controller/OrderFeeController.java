package com.example.interview.controller;


import com.example.interview.service.OrderFeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderFeeController {

    private final OrderFeeService orderFeeService;

    public OrderFeeController(OrderFeeService orderFeeService) {
        this.orderFeeService = orderFeeService;
    }

// TODO: Erstelle hier dein POST Request
}