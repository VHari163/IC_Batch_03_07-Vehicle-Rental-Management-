
public class Main {
    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        Vehicle v1 = new Car(101, "Hyundai Creta", 2000, "Available");
        Vehicle v2 = new Bike(102, "Royal Enfield", 500, "Available");
        Vehicle v3 = new Truck(103, "Tata Truck", 4000, "Available");

        dao.insertVehicle(v1);
        dao.insertVehicle(v2);
        dao.insertVehicle(v3);

        dao.displayAvailableVehicles();

        dao.searchVehicle(101);

        dao.updateAvailability(101, "Rented");

        System.out.println("\n========== RENTAL CHARGES ==========");

        int days = 3;

        Vehicle[] vehicles = {v1, v2, v3};

        for (Vehicle v : vehicles) {
            System.out.println("Vehicle Name: " + v.getVehicleName());
            System.out.println("Vehicle Type: " + v.getClass().getSimpleName());
            System.out.println("Rent Per Day: " + v.getRentPerDay());
            System.out.println("Rental Days: " + days);
            System.out.println("Total Rent: " + v.calculateRent(days));
            System.out.println("-----------------------------------");
        }

        dao.displayAvailableVehicles();
    }
}
