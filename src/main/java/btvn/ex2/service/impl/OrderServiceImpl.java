package btvn.ex2.service.impl;

import btvn.ex2.dto.OrderRequestDTO;
import btvn.ex2.entity.Order;
import btvn.ex2.entity.User;
import btvn.ex2.repository.OrderRepository;
import btvn.ex2.repository.UserRepository;
import btvn.ex2.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;

    private final OrderRepository orderRepository;

    @Override
    public Order createOrder(OrderRequestDTO requestDTO) {

        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user với id={}", requestDTO.getUserId());
                    return new RuntimeException("User không tồn tại");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(requestDTO.getTotalAmount())
                .status("PENDING")
                .build();

        log.info("Tạo order thành công cho userId={}", user.getId());

        return orderRepository.save(order);
    }
}