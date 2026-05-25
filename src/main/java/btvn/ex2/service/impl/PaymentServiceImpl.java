package btvn.ex2.service.impl;

import btvn.ex2.dto.PaymentRequestDTO;
import btvn.ex2.entity.Order;
import btvn.ex2.entity.UserAccount;
import btvn.ex2.repository.OrderRepository;
import btvn.ex2.repository.UserAccountRepository;
import btvn.ex2.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;

    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public void pay(PaymentRequestDTO requestDTO) {

        try {

            if (requestDTO.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(requestDTO.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy order id={}", requestDTO.getOrderId());
                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(requestDTO.getUserId())) {

                log.warn(
                        "User {} không được thanh toán order {}",
                        requestDTO.getUserId(),
                        requestDTO.getOrderId()
                );

                throw new RuntimeException("Order không thuộc user");
            }

            if (order.getStatus().equals("PAID")) {

                log.warn("Order {} đã được thanh toán", order.getId());

                throw new RuntimeException("Order đã PAID");
            }

            UserAccount account = accountRepository
                    .findByUserId(requestDTO.getUserId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy account của userId={}",
                                requestDTO.getUserId()
                        );

                        return new RuntimeException("Account không tồn tại");
                    });

            if (account.getBalance() < requestDTO.getAmount()) {

                log.warn(
                        "Số dư không đủ: userId={}, balance={}",
                        requestDTO.getUserId(),
                        account.getBalance()
                );

                throw new RuntimeException("Không đủ tiền");
            }

            account.setBalance(
                    account.getBalance() - requestDTO.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công: orderId={}, userId={}, amount={}",
                    order.getId(),
                    requestDTO.getUserId(),
                    requestDTO.getAmount()
            );

        } catch (Exception e) {

            log.error("Lỗi hệ thống khi thanh toán", e);

            throw e;
        }
    }
}