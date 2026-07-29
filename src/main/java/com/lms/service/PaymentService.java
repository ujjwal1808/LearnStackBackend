package com.lms.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.lms.dto.OrderRequestDTO;
import com.lms.dto.OrderResponseDTO;
import com.lms.dto.VerifyPaymentDTO;
import com.lms.entities.Course;
import com.lms.entities.Enrollment;
import com.lms.entities.Payment;
import com.lms.entities.PaymentStatus;
import com.lms.entities.User;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import com.lms.repository.PaymentRepository;
import com.lms.repository.UserRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PaymentService {
	private final PaymentRepository paymentRepo;
	private final CourseRepository courseRepo;
	private final UserRepository userRepo;
	private final EnrollmentRepository enrollmentRepo;

	private final RazorpayClient razorpayClient;

	@Value("${razorpay.secret}")
	private String razorpaySecret;
	
	@Value("${razorpay.key}")
	private String razorpayKey;
	
	public String initiatePayment(Long userId, Long courseId) {

		User user = userRepo.findById(userId).orElseThrow();

		Course course = courseRepo.findById(courseId).orElseThrow();

		Payment payment = new Payment();

		payment.setUser(user);
		payment.setCourse(course);
		payment.setAmount(course.getPrice());

		payment.setPaymentStatus(PaymentStatus.CREATED);

		paymentRepo.save(payment);

		return "Redirect To Payment Gateway";
	}

	public OrderResponseDTO createOrder(OrderRequestDTO dto) throws RazorpayException {

	    Course course = courseRepo.findById(dto.getCourseId()).orElseThrow();

	    User user = userRepo.findById(dto.getUserId()).orElseThrow();

	    JSONObject orderRequest = new JSONObject();

	    orderRequest.put("amount", course.getPrice() * 100);

	    orderRequest.put("currency", "INR");

	    orderRequest.put("receipt", "course_" + course.getId());

	    Order order = razorpayClient.orders.create(orderRequest);

	    Payment payment = new Payment();

	    payment.setUser(user);

	    payment.setCourse(course);

	    payment.setAmount(course.getPrice());

	    payment.setOrderId(order.get("id"));

	    payment.setPaymentStatus(PaymentStatus.CREATED);

	    payment.setPaymentDate(LocalDateTime.now());

	    paymentRepo.save(payment);

	    return new OrderResponseDTO(

	            order.get("id"),
	            order.get("amount"),
	            order.get("currency"),
	            razorpayKey

	    );

	}

	public boolean verifyPayment(VerifyPaymentDTO dto) {
		
		System.out.println("VERIFY PAYMENT CALLED");

    Payment payment = paymentRepo.findByOrderId(dto.getOrderId());

    // Already verified?
    if (payment.getPaymentStatus() == PaymentStatus.SUCCESS) {
        return true;
    }

    // Signature verify

    payment.setPaymentId(dto.getPaymentId());
    payment.setSignature(dto.getSignature());
    payment.setPaymentStatus(PaymentStatus.SUCCESS);

    paymentRepo.save(payment);

    // Check enrollment
    boolean alreadyEnrolled = enrollmentRepo.existsByStudentIdAndCourseId(
            payment.getUser().getId(),
            payment.getCourse().getId()
    );

    if (!alreadyEnrolled) {

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(payment.getUser());
        enrollment.setCourse(payment.getCourse());
        enrollment.setCompleted(true);
        enrollment.setEnrollmentDate(LocalDate.now());

        enrollmentRepo.save(enrollment);
    }

    return true;
}


}
