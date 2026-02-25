package com.example.openfiegn.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetQrPaymentClientRes {

    private StatusDTO status;
    private QrPaymentData data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatusDTO {
        private int code;
        private String errorCode;
        private String trxId;
        private String timestamp;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QrPaymentData {
        private String paymentId;
        private String paymentStatus;
        private double amount;
        private String currency;
    }
}