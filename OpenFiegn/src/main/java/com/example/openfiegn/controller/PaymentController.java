package com.example.openfiegn.controller;

import com.example.openfiegn.entity.dto.GetQrPaymentClientRes;
import com.example.openfiegn.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/{paymentId}")
    public GetQrPaymentClientRes check(@PathVariable String paymentId) {
        return paymentService.checkPayment(paymentId);
    }
}