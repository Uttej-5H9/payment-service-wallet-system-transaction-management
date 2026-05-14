package payment_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import payment_service.service.PaymentService;


@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/wallet/topup")
    public ResponseEntity<?> topUpWallet(
            @RequestParam("amount") Double amount,
            @RequestHeader("X-USER-ID") Long userId) {

        return ResponseEntity.ok(paymentService.topUpWallet(userId, amount));
    }


    @GetMapping("/wallet/balance")
    public ResponseEntity<?> balance(
            @RequestHeader("X-USER-ID") Long userId) {

        return ResponseEntity.ok(paymentService.getBalance(userId));
    }


    @PostMapping("/payment/pay")
    public ResponseEntity<?> pay(
            @RequestParam("rideId") Long rideId,
            @RequestHeader("X-USER-ID") Long userId) {

        return ResponseEntity.ok(paymentService.processRidePayment(userId, rideId));
    }


    @PostMapping("/payment/refund")
    public ResponseEntity<?> refund(
            @RequestParam Long rideId) {

        return ResponseEntity.ok(paymentService.refundRide(rideId));
    }
    @GetMapping("/transactions/history")
    public ResponseEntity<?> history(
            @RequestHeader("X-USER-ID") Long userId) {

        return ResponseEntity.ok(paymentService.getTransactionHistory(userId));
    }
}