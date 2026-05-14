package payment_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "wallets",
        indexes = {
                @Index(name = "idx_wallet_user", columnList = "userId")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Double balance;

    private Boolean active;
}