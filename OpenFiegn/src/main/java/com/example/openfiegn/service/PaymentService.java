package com.example.openfiegn.service;

import com.example.openfiegn.client.PaymentClient;
import com.example.openfiegn.entity.dto.GetQrPaymentClientReq;
import com.example.openfiegn.entity.dto.GetQrPaymentClientRes;
import com.example.openfiegn.repository.PaymentLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentClient paymentClient;
    private final PaymentLogRepository paymentLogRepository;

    public GetQrPaymentClientRes checkPayment(String paymentId){
        try {

            GetQrPaymentClientReq.CidClient data =
                    GetQrPaymentClientReq.CidClient.builder()
                            .transactionID(paymentId)
                            .build();

            GetQrPaymentClientReq request =
                    GetQrPaymentClientReq.builder()
                            .data(data)
                            .build();

            GetQrPaymentClientRes response = paymentClient.getStatus(request);

            return response;

        } catch (Exception e) {
            e.printStackTrace(); // IMPORTANT for debugging

            return GetQrPaymentClientRes.builder()
                    .status(GetQrPaymentClientRes.StatusDTO.builder()
                            .code(1)
                            .errorCode("SERVICE_ERROR")
                            .timestamp(String.valueOf(System.currentTimeMillis()))
                            .build())
                    .build();
        }
    }
}
