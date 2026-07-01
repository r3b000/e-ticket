package service;

import entities.Citizen;
import repositories.CitizenRepository;
import java.util.List;

public class CitizenService {

    private final CitizenRepository citizenRepository;

    // The repository is injected via the constructor — no Spring needed
    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }

    public Citizen registerCitizen(String firstname, String lastname, String username,
                                   String password, String email, String phoneNo,
                                   String personalNo, String address) {

        if (firstname == null || firstname.isBlank()) {
            throw new IllegalArgumentException("First name is required.");
        }
        if (personalNo == null || personalNo.isBlank()) {
            throw new IllegalArgumentException("Personal number is required.");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address is required.");
        }

        Citizen citizen = new Citizen(firstname, lastname, username, password, email, phoneNo,
                personalNo, address);

        citizenRepository.save(citizen);
        return citizen;
    }

    public Citizen findById(Long id) { return citizenRepository.findById(id); }
    public List<Citizen> findAll()   { return citizenRepository.findAll(); }

}