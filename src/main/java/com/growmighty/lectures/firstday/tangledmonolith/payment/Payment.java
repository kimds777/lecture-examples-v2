package com.growmighty.lectures.firstday.tangledmonolith.payment;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "payments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    private Payment(BigDecimal amount) {
        validationAmount(amount);
        this.amount = amount;
        this.status = PaymentStatus.READY;
    }

    public static Payment ready(BigDecimal amount) {
        return new Payment(amount);
    }

    public void approve() {
        validationStatus(this.status);
        this.status = PaymentStatus.PAID;
    }

    public void fail() {
        validationStatus(this.status);
        this.status = PaymentStatus.FAILED;
    }

    private void validationAmount(BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("금액은 0보다 커야합니다.");
        }
    }

    private void validationStatus(PaymentStatus status){
        if(status != PaymentStatus.READY) {
            throw new IllegalStateException("결제완료 또는 결제실패 상태는 변경할 수 없습니다.");
        }
    }
}
