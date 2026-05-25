package btvn.ex2.service;

import btvn.ex2.dto.OrderRequestDTO;
import btvn.ex2.entity.Order;

public interface OrderService {

    Order createOrder(OrderRequestDTO requestDTO);
}