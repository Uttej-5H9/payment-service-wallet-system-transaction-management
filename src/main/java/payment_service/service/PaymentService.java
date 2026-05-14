package payment_service.service;


import payment_service.entity.Transaction;

import java.util.List;

public interface PaymentService {

    List<Transaction> getTransactionHistory(Long userId);

    String topUpWallet(Long userId, Double amount);

    Double getBalance(Long userId);

    String processRidePayment(Long userId, Long rideId);

    String refundRide(Long rideId);
}