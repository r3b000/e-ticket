package service;

import entities.*;
import repositories.*;
import java.util.List;


public class FineService {

    private final FineRepository    fineRepository;
    private final VehicleRepository vehicleRepository;
    private final PoliceRepository  policeRepository;

    public FineService(FineRepository fineRepository,
                       VehicleRepository vehicleRepository,
                       PoliceRepository policeRepository) {
        this.fineRepository    = fineRepository;
        this.vehicleRepository = vehicleRepository;
        this.policeRepository  = policeRepository;
    }

    // ── Issue a fine  ─────────────────────────────────────────────────
    public Fine issueFine(Long vehicleId, Long officerId, String reason, double amount, String issuedLocation) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId);
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle not found: " + vehicleId);
        }

        Police officer = policeRepository.findById(officerId);
        if (officer == null) {
            throw new IllegalArgumentException("Officer not found: " + officerId);
        }

        if (issuedLocation == null || issuedLocation.isBlank()) {
            throw new IllegalArgumentException("Issued location is required.");
        }

        Fine fine = new Fine(reason, amount, issuedLocation, vehicle, officer);
        fineRepository.save(fine);

        System.out.println("Fine issued: " + fine);
        return fine;
    }

    // ── Get all fines  ────────────────────────────────────────────────
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // ── Search by citizen (Step 6) ────────────────────────────────────────────
    public List<Fine> getFinesByCitizen(Long citizenId) {
        List<Fine> fines = fineRepository.findByCitizenId(citizenId);
        System.out.println("Found " + fines.size() + " fine(s) for citizen id=" + citizenId);
        return fines;
    }

    // ── Search by plate  ──────────────────────────────────────────────
    public List<Fine> getFinesByPlate(String plateNumber) {
        List<Fine> fines = fineRepository.findByPlateNumber(plateNumber);
        System.out.println("Found " + fines.size() + " fine(s) for plate " + plateNumber);
        return fines;
    }

    // ── Update reason ────────────────────────────────────────────────
    public Fine updateReason(Long fineId, String newReason) {
        Fine fine = fineRepository.findById(fineId);
        if (fine == null) throw new IllegalArgumentException("Fine not found: " + fineId);
        fine.setReason(newReason);
        Fine updated = fineRepository.update(fine);
        System.out.println("Fine #" + fineId + " reason updated to: \"" + newReason + "\"");
        return updated;
    }

    // ── Pay a fine ─────────────────────────────────────────
    public void payFine(Long fineId) {
        Fine fine = fineRepository.findById(fineId);
        if (fine == null) {
            System.out.println("Fine not found.");
            return;
        }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println("Fine is already PAID.");
            return;
        }

        if (fine.getStatus() == FineStatus.CANCELLED) {
            System.out.println("Cancelled fine cannot be paid.");
            return;
        }

        fine.setStatus(FineStatus.PAID);
        fine.setPaidAt(java.time.LocalDateTime.now());
        fineRepository.update(fine);
    }

    // ── Cancel a fine ───────────────────────────────────────────────
    public void cancelFine(Long fineId) {
        Fine fine = fineRepository.findById(fineId);
        if (fine == null) { System.out.println(" Fine #" + fineId + " not found."); return; }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println(" Fine #" + fineId + " is PAID and cannot be cancelled.");
            return;
        }
        if (fine.getStatus() == FineStatus.CANCELLED) {
            System.out.println(" Fine #" + fineId + " is already CANCELLED.");
            return;
        }

        fine.setStatus(FineStatus.CANCELLED);
        fineRepository.update(fine);
        System.out.println(" Fine #" + fineId + " cancelled.");
    }

}