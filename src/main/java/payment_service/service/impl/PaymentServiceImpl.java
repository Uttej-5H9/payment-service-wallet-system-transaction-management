package payment_service.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import payment_service.entity.PaymentStatus;
import payment_service.entity.Transaction;
import payment_service.entity.Wallet;
import payment_service.repository.TransactionRepository;
import payment_service.repository.WalletRepository;
import payment_service.service.PaymentService;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public PaymentServiceImpl(WalletRepository walletRepository,
                               TransactionRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;

    }


    @Override
    public List<Transaction> getTransactionHistory(Long userId) {
        return transactionRepository.findByPayerId(userId);
    }


    @Override
    @Transactional
    public String topUpWallet(Long userId, Double amount) {

        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);

        return "Wallet Topup Successful";
    }


    @Override
    public Double getBalance(Long userId) {

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return wallet.getBalance();
    }


    @Override
    @Transactional
    public String processRidePayment(Long userId, Long rideId) {

        if (transactionRepository.findByRideId(rideId).isPresent()) {
            return "Payment already done";
        }

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        double fare = 200.0;

        if (wallet.getBalance() < fare) {
            return "Insufficient balance";
        }

        wallet.setBalance(wallet.getBalance() - fare);
        walletRepository.save(wallet);

        Transaction tx = new Transaction();
        tx.setRideId(rideId);
        tx.setPayerId(userId);
        tx.setDriverId(2L);
        tx.setAmount(fare);
        tx.setStatus(PaymentStatus.SUCCESS);
        tx.setTransactionReference(UUID.randomUUID().toString());
        tx.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(tx);

        return "Payment Successful";
    }


    @Override
    @Transactional
    public String refundRide(Long rideId) {

        Transaction tx = transactionRepository.findByRideId(rideId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (tx.getStatus() == PaymentStatus.REFUNDED) {
            return "Already refunded";
        }

        Wallet wallet = walletRepository.findByUserId(tx.getPayerId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        wallet.setBalance(wallet.getBalance() + tx.getAmount());
        walletRepository.save(wallet);

        tx.setStatus(PaymentStatus.REFUNDED);
        transactionRepository.save(tx);

        return "Refund Successful";
    }
}