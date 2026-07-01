package org.internship;

import entities.Citizen;
import entities.Fine;
import entities.Police;
import entities.Vehicle;
import repositories.CitizenRepository;
import repositories.FineRepository;
import repositories.PoliceRepository;
import repositories.VehicleRepository;
import service.CitizenService;
import service.FineService;
import service.PoliceService;
import service.VehicleService;
import util.JpaUtil;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        CitizenRepository citizenRepo = new CitizenRepository();
        PoliceRepository policeRepo = new PoliceRepository();
        VehicleRepository vehicleRepo = new VehicleRepository();
        FineRepository fineRepo = new FineRepository();

        CitizenService citizenService = new CitizenService(citizenRepo);
        PoliceService policeService = new PoliceService(policeRepo);
        VehicleService vehicleService = new VehicleService(vehicleRepo, citizenRepo);
        FineService fineService = new FineService(fineRepo, vehicleRepo, policeRepo);

        boolean running = true;

        header("E-Ticket Fine Management System");

        while (running) {
            printMenu();
            int choice = readInt("Choose option: ");

            try {
                switch (choice) {
                    case 1 -> addPolice(policeService);
                    case 2 -> addCitizen(citizenService);
                    case 3 -> registerVehicle(vehicleService);
                    case 4 -> issueFine(fineService);
                    case 5 -> showAllFines(fineService);
                    case 6 -> searchFinesByCitizen(fineService);
                    case 7 -> searchFinesByPlate(fineService);
                    case 8 -> updateFineReason(fineService);
                    case 9 -> payFine(fineService);
                    case 10 -> cancelFine(fineService);
                    case 11 -> listCitizens(citizenService);
                    case 12 -> listPolice(policeService);
                    case 13 -> listVehicles(vehicleService);
                    case 0 -> {
                        running = false;
                        line();
                        System.out.println("Exiting application...");
                    }
                    default -> System.out.println("Invalid option. Please choose from the menu.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        JpaUtil.shutdown();
        scanner.close();
    }

    private static void printMenu() {
        line();
        System.out.println("1.  Add police officer");
        System.out.println("2.  Add citizen");
        System.out.println("3.  Register vehicle");
        System.out.println("4.  Issue fine");
        System.out.println("5.  Show all fines");
        System.out.println("6.  Search fines by citizen ID");
        System.out.println("7.  Search fines by plate number");
        System.out.println("8.  Update fine reason");
        System.out.println("9.  Pay fine");
        System.out.println("10. Cancel fine");
        System.out.println("11. List citizens");
        System.out.println("12. List police officers");
        System.out.println("13. List vehicles");
        System.out.println("0.  Exit");
        line();
    }

    private static void addPolice(PoliceService policeService) {
        header("Add Police Officer");

        String firstname = readLine("First name: ");
        String lastname = readLine("Last name: ");
        String username = readLine("Username: ");
        String password = readLine("Password: ");
        String email = readLine("Email: ");
        String phoneNo = readLine("Phone number: ");
        String badgeNo = readLine("Badge number: ");
        String cityCode = readLine("City code: ");
        String operatingZone = readLine("Operating zone: ");

        Police police = policeService.registerOfficer(
                firstname, lastname, username, password,
                email, phoneNo, badgeNo, cityCode, operatingZone
        );

        System.out.println("Created successfully:");
        System.out.println(police);
    }

    private static void addCitizen(CitizenService citizenService) {
        header("Add Citizen");

        String firstname = readLine("First name: ");
        String lastname = readLine("Last name: ");
        String username = readLine("Username: ");
        String password = readLine("Password: ");
        String email = readLine("Email: ");
        String phoneNo = readLine("Phone number: ");
        String personalNo = readLine("Personal number: ");
        String address = readLine("Address: ");

        Citizen citizen = citizenService.registerCitizen(
                firstname, lastname, username, password,
                email, phoneNo, personalNo, address
        );

        System.out.println("Created successfully:");
        System.out.println(citizen);
    }

    private static void registerVehicle(VehicleService vehicleService) {
        header("Register Vehicle");

        Long citizenId = readLong("Citizen ID: ");
        String plateNumber = readLine("Plate number: ");
        String make = readLine("Make: ");
        String model = readLine("Model: ");
        int year = readInt("Year: ");

        Vehicle vehicle = vehicleService.registerVehicle(
                citizenId, plateNumber, make, model, year
        );

        System.out.println("Vehicle registered successfully:");
        System.out.println(vehicle);
    }

    private static void issueFine(FineService fineService) {
        header("Issue Fine");

        Long vehicleId = readLong("Vehicle ID: ");
        Long officerId = readLong("Officer ID: ");
        String reason = readLine("Reason: ");
        double amount = readDouble("Amount: ");
        String issuedLocation = readLine("Issued location: ");

        Fine fine = fineService.issueFine(
                vehicleId, officerId, reason, amount, issuedLocation
        );

        System.out.println("Fine issued successfully:");
        System.out.println(fine);
    }

    private static void showAllFines(FineService fineService) {
        header("All Fines");

        List<Fine> fines = fineService.getAllFines();

        if (fines.isEmpty()) {
            System.out.println("No fines found.");
            return;
        }

        for (Fine fine : fines) {
            System.out.println(fine);
        }
    }

    private static void searchFinesByCitizen(FineService fineService) {
        header("Search Fines By Citizen ID");

        Long citizenId = readLong("Citizen ID: ");
        List<Fine> fines = fineService.getFinesByCitizen(citizenId);

        if (fines.isEmpty()) {
            System.out.println("No fines found for this citizen.");
            return;
        }

        for (Fine fine : fines) {
            System.out.println(fine);
        }
    }

    private static void searchFinesByPlate(FineService fineService) {
        header("Search Fines By Plate Number");

        String plate = readLine("Plate number: ");
        List<Fine> fines = fineService.getFinesByPlate(plate);

        if (fines.isEmpty()) {
            System.out.println("No fines found for this plate.");
            return;
        }

        for (Fine fine : fines) {
            System.out.println(fine);
        }
    }

    private static void updateFineReason(FineService fineService) {
        header("Update Fine Reason");

        Long fineId = readLong("Fine ID: ");
        String newReason = readLine("New reason: ");

        Fine updatedFine = fineService.updateReason(fineId, newReason);
        System.out.println("Updated successfully:");
        System.out.println(updatedFine);
    }

    private static void payFine(FineService fineService) {
        header("Pay Fine");

        Long fineId = readLong("Fine ID: ");
        fineService.payFine(fineId);
    }

    private static void cancelFine(FineService fineService) {
        header("Cancel Fine");

        Long fineId = readLong("Fine ID: ");
        fineService.cancelFine(fineId);
    }

    private static void listCitizens(CitizenService citizenService) {
        header("Citizens");

        List<Citizen> citizens = citizenService.findAll();

        if (citizens.isEmpty()) {
            System.out.println("No citizens found.");
            return;
        }

        for (Citizen citizen : citizens) {
            System.out.println(
                    "ID: " + citizen.getId() +
                            " | Name: " + citizen.getFirstname() + " " + citizen.getLastname() +
                            " | Personal No: " + citizen.getPersonalNo() +
                            " | Address: " + citizen.getAddress()
            );
        }
    }

    private static void listPolice(PoliceService policeService) {
        header("Police Officers");

        List<Police> policeList = policeService.findAll();

        if (policeList.isEmpty()) {
            System.out.println("No police officers found.");
            return;
        }

        for (Police police : policeList) {
            System.out.println(
                    "ID: " + police.getId() +
                            " | Name: " + police.getFirstname() + " " + police.getLastname() +
                            " | Badge: " + police.getBadgeNo() +
                            " | City Code: " + police.getCityCode() +
                            " | Zone: " + police.getOperatingZone()
            );
        }
    }

    private static void listVehicles(VehicleService vehicleService) {
        header("Vehicles");

        List<Vehicle> vehicles = vehicleService.findAll();

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle vehicle : vehicles) {
            String ownerName = vehicle.getCitizen() != null
                    ? vehicle.getCitizen().getFirstname() + " " + vehicle.getCitizen().getLastname()
                    : "Unknown";

            Long ownerId = vehicle.getCitizen() != null
                    ? vehicle.getCitizen().getId()
                    : null;

            System.out.println(
                    "ID: " + vehicle.getId() +
                            " | Plate: " + vehicle.getPlateNumber() +
                            " | Car: " + vehicle.getMake() + " " + vehicle.getModel() +
                            " | Year: " + vehicle.getYear() +
                            " | Owner ID: " + ownerId +
                            " | Owner: " + ownerName
            );
        }
    }

    private static void header(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    private static void line() {
        System.out.println("--------------------------------------------------");
    }

    private static String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static Long readLong(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid ID.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a decimal number.");
            }
        }
    }
}