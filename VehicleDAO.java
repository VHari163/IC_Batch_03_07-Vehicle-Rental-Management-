
import java.sql.*;

public class VehicleDAO {

    public void insertVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicle.getVehicleId());
            ps.setString(2, vehicle.getVehicleName());
            ps.setString(3, vehicle.getClass().getSimpleName());
            ps.setDouble(4, vehicle.getRentPerDay());
            ps.setString(5, vehicle.getAvailability());

            ps.executeUpdate();
            System.out.println("Vehicle inserted successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayAvailableVehicles() {
        String sql = "SELECT * FROM vehicles WHERE availability = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Available");

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n========== AVAILABLE VEHICLES ==========");

                while (rs.next()) {
                    System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                    System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                    System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                    System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                    System.out.println("Availability: " + rs.getString("availability"));
                    System.out.println("-----------------------------------");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchVehicle(int vehicleId) {
        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n========== VEHICLE DETAILS ==========");
                    System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                    System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                    System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                    System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                    System.out.println("Availability: " + rs.getString("availability"));
                } else {
                    System.out.println("Vehicle not found");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateAvailability(int vehicleId, String availability) {
        String sql = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, availability);
            ps.setInt(2, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle availability updated successfully");
            } else {
                System.out.println("Vehicle ID not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteVehicle(int vehicleId) {
        String sql = "DELETE FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully");
            } else {
                System.out.println("Vehicle ID not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
