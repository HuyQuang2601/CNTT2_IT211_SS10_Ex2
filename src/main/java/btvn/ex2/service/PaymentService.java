package btvn.ex2.service;

import btvn.ex2.dto.PaymentRequestDTO;

public interface PaymentService {

    void pay(PaymentRequestDTO requestDTO);
}