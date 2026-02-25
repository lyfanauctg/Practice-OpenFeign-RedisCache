package com.example.openfiegn.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "payment_log")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PaymentLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentId;

    @Lob
    @Column(name = "response_body")
    private String responseBody;

    private String status;
    private LocalDate createdAt;
}
