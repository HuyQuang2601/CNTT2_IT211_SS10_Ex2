package btvn.ex2.controller;

import btvn.ex2.dto.PaymentRequestDTO;
import btvn.ex2.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @Valid @RequestBody PaymentRequestDTO requestDTO
    ) {

        paymentService.pay(requestDTO);

        return "Thanh toán thành công";
    }
}