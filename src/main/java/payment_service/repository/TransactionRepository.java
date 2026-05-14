package payment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import payment_service.entity.PaymentStatus;
import payment_service.entity.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    boolean existsByRideIdAndStatus(Long rideId, PaymentStatus status);

    Optional<Transaction> findByRideId(Long rideId);

    List<Transaction> findByPayerId(Long payerId);

}