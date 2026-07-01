package service;

import entities.Citizen;
import entities.Vehicle;
import repositories.CitizenRepository;
import repositories.VehicleRepository;
import java.util.List;

public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final CitizenRepository citizenRepository;

    public VehicleService(VehicleRepository vehicleRepository,
                          CitizenRepository citizenRepository) {
        this.vehicleRepository = vehicleRepository;
        this.citizenRepository  = citizenRepository;
    }

    public Vehicle registerVehicle(Long citizenId, String plateNumber,
                                   String make, String model, int year) {
        Citizen citizen = citizenRepository.findById(citizenId);
        if (citizen == null) throw new IllegalArgumentException("Citizen not found: " + citizenId);

        Vehicle vehicle = new Vehicle(plateNumber, make, model, year);
        vehicle.setCitizen(citizen);
        vehicleRepository.save(vehicle);

        System.out.println("✔  Vehicle registered: " + vehicle + " → owner: " + citizen.getFirstname());
        return vehicle;
    }

    public Vehicle findById(Long id)         { return vehicleRepository.findById(id); }
    public Vehicle findByPlate(String plate) { return vehicleRepository.findByPlate(plate); }
    public List<Vehicle> findAll()           { return vehicleRepository.findAll(); }
}