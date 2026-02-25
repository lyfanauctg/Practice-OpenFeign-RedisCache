package com.example.openfiegn.entity.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetQrPaymentClientReq {

    private CidClient data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CidClient {
        private String amount;
        private String bankRef;
        private String currency;
        private String errorCode;
        private String message;
        private String paymentDate;
        private String paymentType;
        private String transactionID;
        private String trxRef;
        private String srcAccName;
        private String srcAccNumber;
        private String srcBankName;
        private String bakongHash;
    }
}