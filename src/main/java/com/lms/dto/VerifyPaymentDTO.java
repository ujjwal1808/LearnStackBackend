package com.lms.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerifyPaymentDTO{

private String paymentId;

private String orderId;

private String signature;

}