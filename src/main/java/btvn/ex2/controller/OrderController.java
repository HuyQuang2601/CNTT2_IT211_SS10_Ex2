package btvn.ex2.controller;

import btvn.ex2.dto.OrderRequestDTO;
import btvn.ex2.entity.Order;
import btvn.ex2.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order createOrder(
            @Valid @RequestBody OrderRequestDTO requestDTO
    ) {

        return orderService.createOrder(requestDTO);
    }
}