package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// A Police officer extends User and adds a unique badge number.
// An officer can issue many Fines.


@Getter
@Setter
@Entity
@Table(name = "police")
@PrimaryKeyJoinColumn(name = "police_id")
public class Police extends User {

    @Column(name = "badge_no", nullable = false, unique = true, length = 20)
    private String badgeNo;

    @Column(name = "city_code", nullable = false, length = 10)
    private String cityCode;

    @Column(name = "operating_zone", nullable = false, length = 50)
    private String operatingZone;

    @OneToMany(mappedBy = "officer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Fine> issuedFines = new ArrayList<>();

    public Police() {}

    public Police(String firstname, String lastname, String username,
                  String password, String email, String phoneNo, String badgeNo,
                  String cityCode, String operatingZone) {
        super(firstname, lastname, username, password, email, phoneNo);
        this.badgeNo = badgeNo;
        this.cityCode = cityCode;
        this.operatingZone = operatingZone;

    }

    @Override
    public String toString() {
        return "Police{" + super.toString()
                + ", badgeNo='" + badgeNo + '\''
                + ", cityCode='" + cityCode + '\''
                + ", operatingZone='" + operatingZone + '\''
                + '}';
    }
}