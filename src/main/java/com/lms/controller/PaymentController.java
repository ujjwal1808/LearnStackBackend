package com.lms.controller;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.OrderRequestDTO;
import com.lms.dto.VerifyPaymentDTO;
import com.lms.service.PaymentService;
import com.razorpay.RazorpayException;


import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class PaymentController {
	private final PaymentService paymentService;

	@PostMapping("/create-order")
	public ResponseEntity<?> createOrder(

			@RequestBody OrderRequestDTO dto

	) throws RazorpayException {

		System.out.println(dto);
		Object order = paymentService.createOrder(dto);

		return ResponseEntity.ok(order);

	}

	@PostMapping("/verify")
	public ResponseEntity<?> verifyPayment(
	        @RequestBody VerifyPaymentDTO dto) throws Exception {

	    boolean success = paymentService.verifyPayment(dto);

	    if(success){
	        return ResponseEntity.ok("Payment Verified");
	    }

	    return ResponseEntity.badRequest().body("Payment Failed");
	}

}
