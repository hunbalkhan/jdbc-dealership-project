package com.pluralsight;


import java.util.ArrayList;
import java.util.List;

public class Dealership {

    private int dealershipId;
    private String name;
    private String address;
    private String phone;
    private ArrayList<Vehicle> inventory;
    private VehicleDAO vehicleDao;

    public Dealership(int dealershipId, String name, String address, String phone, VehicleDAO vehicleDao) {
        this.dealershipId = dealershipId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.vehicleDao = vehicleDao;
        this.inventory = new ArrayList<>();
    }

    // Getters & Setters
    public int getDealershipId() {
        return dealershipId;
    }
    public void setDealershipId(int dealershipId) {
        this.dealershipId = dealershipId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Vehicle> getAllVehicles() {
        // implement this fully in Phase 2
        return vehicleDao.findByPriceRange(0, Double.MAX_VALUE);  // Gets all vehicles
    }

    // Searching methods
    public List<Vehicle> getVehiclesByPrice(double min, double max) {
        return vehicleDao.findByPriceRange(min, max);
    }

    public List<Vehicle> getVehiclesByMakeModel(String make, String model) {
        return vehicleDao.findByMakeModel(make, model);
    }

    public List<Vehicle> getVehiclesByYear(int min, int max) {
        return vehicleDao.findByYearRange(min, max);
    }

    public List<Vehicle> getVehiclesByColor(String color) {
        return vehicleDao.findByColor(color);
    }

    public List<Vehicle> getVehiclesByMileage(int min, int max) {
        return vehicleDao.findByMileage(min, max);
    }

    public List<Vehicle> getVehiclesByType(String vehicleType) {
        return vehicleDao.findByType(vehicleType);
    }

    // phase 2
    public Vehicle findVehicleByVin(int vin) {
       return vehicleDao.findByVin(vin);
    }

    // phase 2
    public void addVehicle(Vehicle vehicle) {
        // Delegate to VehicleDao, passing the dealership ID
        vehicleDao.addVehicle(vehicle, this.dealershipId);
    }

    // phase 2
    public void removeVehicle(Vehicle vehicle) {
        // Delegate to VehicleDao, passing the vehicle's VIN
        vehicleDao.removeVehicle(vehicle.getVin());
    }
}
