package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * A Vehicle belongs to one Citizen and can accumulate many Fines.
 *
 * @ManyToOne citizen  → many vehicles can belong to one citizen
 * @OneToMany fines    → one vehicle can have many fines
 */
@Getter
@Setter
@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plate_number", nullable = false, unique = true, length = 20)
    private String plateNumber;

    @Column(name = "make", nullable = false, length = 50)
    private String make;

    @Column(name = "model", nullable = false, length = 50)
    private String model;

    @Column(name = "year", nullable = false)
    private int year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "citizen_id", nullable = false)
    private Citizen citizen;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Fine> fines = new ArrayList<>();

    public Vehicle() {}

    public Vehicle(String plateNumber, String make, String model, int year) {
        this.plateNumber = plateNumber;
        this.make        = make;
        this.model       = model;
        this.year        = year;
    }


    @Override
    public String toString() {
        return "Vehicle{plate=" + plateNumber + ", " + year + " " + make + " " + model + "}";
    }
}