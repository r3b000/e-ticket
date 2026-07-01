package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

// A Citizen extends User and can own many Vehicles.

@Getter
@Setter
@Entity
@Table(name = "citizen")
@PrimaryKeyJoinColumn(name = "citizen_id")
public class Citizen extends User {

    @Column(name = "personal_no", nullable = false, unique = true, length = 20)
    private String personalNo;

    @Column(name = "address", nullable = false, length = 150)
    private String address;

    @OneToMany(mappedBy = "citizen",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Vehicle> vehicles = new ArrayList<>();

    public Citizen(){ }

    public Citizen(String firstname, String lastname, String username,
                   String password, String email, String phoneNo,
                   String personalNo, String address) {

        super(firstname, lastname, username, password, email, phoneNo);
        this.personalNo = personalNo;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Citizen{" + super.toString()
                + ", personalNo=" + personalNo + '\'' +
                ", address='" + address + '\''
                + '}';
    }
}