package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private PaymentRepository paymentRepository;

	@Override
	public Payment createPayment(Payment payment) {
		return paymentRepository.save(payment);
	}

	@Override
	public Payment getPaymentById(Long id) {
		return paymentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found with id " + id));
	}

	@Override
	public List<Payment> getAllPayments() {
		return paymentRepository.findAll();
	}

	@Override
	public Payment updatePayment(Long id, Payment payment) {
		Payment existing = getPaymentById(id);
		existing.setAmount(payment.getAmount());
		existing.setPaymentDate(payment.getPaymentDate());
		existing.setMemberId(payment.getMemberId());
		return paymentRepository.save(existing);
	}

	@Override
	public void deletePayment(Long id) {
		Payment existing = getPaymentById(id);
		paymentRepository.delete(existing);
	}
}