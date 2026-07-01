package service;

import entities.Police;
import repositories.PoliceRepository;
import java.util.List;

public class PoliceService {

    private final PoliceRepository policeRepository;

    public PoliceService(PoliceRepository policeRepository) {
        this.policeRepository = policeRepository;
    }

    public Police registerOfficer(String firstname, String lastname, String username,
                                  String password, String email, String phoneNo,
                                  String badgeNo, String cityCode, String operatingZone) {

        if (badgeNo == null || badgeNo.isBlank()) {
            throw new IllegalArgumentException("Badge number is required.");
        }
        if (cityCode == null || cityCode.isBlank()) {
            throw new IllegalArgumentException("City code is required.");
        }
        if (operatingZone == null || operatingZone.isBlank()) {
            throw new IllegalArgumentException("Operating zone is required.");
        }

        Police officer = new Police(firstname, lastname, username, password, email, phoneNo,
                badgeNo, cityCode, operatingZone);

        policeRepository.save(officer);
        return officer;
    }

    public Police findById(Long id)   { return policeRepository.findById(id); }
    public List<Police> findAll()     { return policeRepository.findAll(); }
}