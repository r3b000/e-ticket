package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * A Fine is issued by a Police officer against a Vehicle.
 *
 * status is stored as STRING in DB ("UNPAID"/"PAID"/"CANCELLED") — safer than ORDINAL.
 * Default status = UNPAID. Default issuedAt = now(). Both are set at field level.
 */
@Entity
@Getter
@Setter
@Table(name = "fine")
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reason", nullable = false, length = 255)
    private String reason;

    @Column(name = "issued_location", nullable = false, length = 150)
    private String issuedLocation;

    @Column(name = "amount", nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private FineStatus status = FineStatus.UNPAID;

    @Column(name = "issued_at", nullable = false)
    private LocalDateTime issuedAt = LocalDateTime.now();

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "officer_id", nullable = false)
    private Police officer;

    public Fine() {}

    public Fine(String reason, double amount, String issuedLocation, Vehicle vehicle, Police officer) {
        this.reason = reason;
        this.amount = amount;
        this.issuedLocation = issuedLocation;
        this.vehicle = vehicle;
        this.officer = officer;
    }

    @Override
    public String toString() {
        return "Fine{id=" + id +
                ", reason='" + reason + '\'' +
                ", amount=" + amount +
                ", issuedLocation='" + issuedLocation + '\'' +
                ", status=" + status +
                ", paidAt=" + paidAt +
                ", plate=" + (vehicle != null ? vehicle.getPlateNumber() : "N/A") +
                '}';
    }
}