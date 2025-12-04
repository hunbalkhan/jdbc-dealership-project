package com.pluralsight;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    private DataSource dataSource;

    public VehicleDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // 1. Find vehicles by price range
    public List<Vehicle> findByPriceRange(double minPrice, double maxPrice) {
        // empty list
        List<Vehicle> vehicles = new ArrayList<>();
        // SQL query with placeholders ? for parameters
        String query = "SELECT * FROM vehicles WHERE price BETWEEN ? AND ?";

        try (
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
        ) {
            // set first ? to minPrice
            statement.setDouble(1, minPrice);
            // set second ? to maxPrice
            statement.setDouble(2, maxPrice);

            // Execute the query and get results
            ResultSet results = statement.executeQuery();

            // Loop through each row in the results
            while (results.next()) {
                Vehicle vehicle = createVehicleFromResult(results);
                // add vehicle to our list
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicles by price: " + e.getMessage());
        }
        return vehicles;
    }


    // 2. Find vehicle by make/model
    public List<Vehicle> findByMakeModel(String make, String model) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE make = ? AND model = ?";

        try (
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ) {
            statement.setString(1, make);
            statement.setString(2, model);
            ResultSet results = statement.executeQuery();

            while (results.next()) {
                Vehicle vehicle = createVehicleFromResult(results);
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicles by year: " + e.getMessage());
        }
        return vehicles;
    }

    // 3. Find vehicles by year
    public List<Vehicle> findByYearRange(int minYear, int maxYear) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE year BETWEEN ? AND ?";

        try (
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
        ) {
            statement.setInt(1, minYear);
            statement.setInt(2, maxYear);
            ResultSet results = statement.executeQuery();

            while (results.next()) {
                Vehicle vehicle = createVehicleFromResult(results);
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicles by make/model: " + e.getMessage());
        }
        return vehicles;
    }

    // 4. Find vehicles by color
    public List<Vehicle> findByColor(String color) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE color = ?";

        try (
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ) {
            statement.setString(1, color);
            ResultSet results = statement.executeQuery();

            while (results.next()) {
                Vehicle vehicle = createVehicleFromResult(results);
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicles by color: " + e.getMessage());
        }
        return vehicles;
    }

    // 5. Find by mileage
    public List<Vehicle> findByMileage(int minMileage, int maxMileage) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE odometer BETWEEN ? AND ?";

        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
        ) {
            statement.setInt(1, minMileage);
            statement.setInt(2, maxMileage);
            ResultSet results = statement.executeQuery();

            while (results.next()) {
                Vehicle vehicle = createVehicleFromResult(results);
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicles by mileage: " + e.getMessage());
        }
        return vehicles;
    }


    public List<Vehicle> findByType(String vehicleType) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE vehicle_type = ?";

        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
        ) {
            statement.setString(1, vehicleType);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Vehicle vehicle = createVehicleFromResult(resultSet);
                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            System.out.println("Error finding vehicles by type: " + e.getMessage());
        }
        return vehicles;
    }

    public Vehicle findByVin(int vin) {
        String query = "SELECT * FROM vehicles WHERE vin = ?";

        try(
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ) {
            // set parameter
            statement.setInt(1, vin);
            // execute query
            ResultSet results = statement.executeQuery();
            // check if found
            if (results.next()) {
                // Create and return the vehicle
                return createVehicleFromResult(results);
            }
        } catch (SQLException e) {
            System.out.println("Error finding vehicle by VIN: " + e.getMessage());
        }
        return null; // if not found
    }

    // phase 2, add new vehicle
    public void addVehicle(Vehicle vehicle, int dealershipId) {

        //  SQL query
        String insertQuery = "INSERT INTO vehicles (vin, year, make, model, vehicle_type, color, odometer, price, SOLD) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String insertInventoryQuery = "INSERT INTO inventory (dealership_id, vin) VALUES (?, ?)";
        try (
            Connection connection = dataSource.getConnection();
            ){
            // First, insert the vehicle into vehicles table
            try (PreparedStatement statement = connection.prepareStatement(insertQuery)) {

                // Set all the parameters for the vehicle
                statement.setInt(1, vehicle.getVin());           // vin
                statement.setInt(2, vehicle.getYear());          // year
                statement.setString(3, vehicle.getMake());       // make
                statement.setString(4, vehicle.getModel());      // model
                statement.setString(5, vehicle.getVehicleType()); // vehicle_type
                statement.setString(6, vehicle.getColor());      // color
                statement.setInt(7, vehicle.getOdometer());      // odometer
                statement.setDouble(8, vehicle.getPrice());      // price
                statement.setBoolean(9, false);                  // SOLD = false (new vehicle)

                statement.executeUpdate();
                System.out.println("Vehicle added to vehicles table successfully!");
            }
            // Second, link the vehicle to the dealership in inventory table
            try (PreparedStatement inventoryStatement = connection.prepareStatement(insertInventoryQuery)){
                inventoryStatement.setInt(1, dealershipId);
                inventoryStatement.setInt(2, vehicle.getVin());

                inventoryStatement.executeUpdate();
                System.out.println("Vehicle linked to dealership in inventory table!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
        }
    }

    // phase 2 remove
    public void removeVehicle(int vin) {
        // delete from inventory table first (because of foreign key)
        String deleteInventoryQuery = "DELETE FROM inventory WHERE vin = ?";

        String deleteVehicleQuery = "DELETE FROM vehicles WHERE vin = ?";

        try (
            Connection connection = dataSource.getConnection();
            ){
            try (PreparedStatement invStatement = connection.prepareStatement(deleteInventoryQuery)) {
                invStatement.setInt(1, vin);

                int rowsChanged = invStatement.executeUpdate();

                if (rowsChanged > 0) {
                    System.out.println("Vehicle removed from inventory table.");
                }
            }
            try (PreparedStatement vehicleStatement = connection.prepareStatement(deleteVehicleQuery)){
                vehicleStatement.setInt(1, vin);
                // Set the VIN to delete
                int rowsChanged = vehicleStatement.executeUpdate();
                // Execute the delete
                if (rowsChanged > 0) {
                    System.out.println("Vehicle removed from vehicles table successfully!");
                } else {
                    System.out.println("No vehicle found with VIN: " + vin);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error removing vehicle: " + e.getMessage());
        }
    }

    // helper method to create result set row
    private Vehicle createVehicleFromResult(ResultSet result) throws SQLException {

        // by column name
        int vin = result.getInt("vin");
        int year = result.getInt("year");
        String make = result.getString("make");
        String model = result.getString("model");
        String vehicleType = result.getString("vehicle_type");
        String color = result.getString("color");
        int odometer = result.getInt("odometer");
        double price = result.getDouble("price");

        // Create and return new Vehicle object with new data
        return new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
    }
}


