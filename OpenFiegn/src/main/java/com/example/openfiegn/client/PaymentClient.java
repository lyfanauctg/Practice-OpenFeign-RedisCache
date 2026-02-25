package com.example.openfiegn.client;

import com.example.openfiegn.entity.dto.GetQrPaymentClientReq;
import com.example.openfiegn.entity.dto.GetQrPaymentClientRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-client", url = "http://localhost:8080")
public interface PaymentClient {

    @PostMapping("/v1/api/transactions/get-qr-payment-status")
    GetQrPaymentClientRes getStatus(@RequestBody GetQrPaymentClientReq req);
}
