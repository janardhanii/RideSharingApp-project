import java.util.Scanner;

class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

abstract class Ride {
    private String drivername;
    private String vehiclenumber;
    private double distance;

    public Ride(String drivername, String vehiclenumber, double distance) {
        this.drivername = drivername;
        this.vehiclenumber = vehiclenumber;
        this.distance = distance;
    }

    public String getDrivername() {
        return drivername;
    }

    public String getVehiclenumber() {
        return vehiclenumber;
    }

    public double getDistance() {
        return distance;
    }

    public abstract double calculateFare();
}

// bike ride subclass
class BikeRide extends Ride {
    public BikeRide(String drivername, String vehiclenumber, double distance) {
        super(drivername, vehiclenumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 10;
    }
}

// car ride subclass
class CarRide extends Ride {
    public CarRide(String drivername, String vehiclenumber, double distance) {
        super(drivername, vehiclenumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 20;
    }
}

public class RideSharingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String rideType = sc.nextLine().trim().toLowerCase();
            double distance = Double.parseDouble(sc.nextLine().trim());

            if (distance <= 0) {
                System.out.println("Distance must be greater than zero.");
                return;
            }

            Ride ride;

            
            if (rideType.equals("bike")) {
                ride = new BikeRide("seetha", "TS9989", distance);
            } else if (rideType.equals("car")) {
                ride = new CarRide("geetha", "TS8898", distance);
            } else {
                throw new InvalidRideTypeException("Entered invalid ride type .");
            }

            System.out.println("Driver: " + ride.getDrivername());
            System.out.println("Vehicle No: " + ride.getVehiclenumber());
            System.out.printf("Distance: %.1f km\n", ride.getDistance());
            System.out.printf("Fare: ₹%.1f\n", ride.calculateFare());

        } catch (InvalidRideTypeException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid distance input.");
        } finally {
            sc.close();
        }
    }
}
