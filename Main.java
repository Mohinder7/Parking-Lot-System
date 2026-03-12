import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot(5);
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Show Available Slots");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter vehicle number: ");
                    String number = sc.nextLine();

                    System.out.print("Enter vehicle type: ");
                    String type = sc.nextLine();

                    Vehicle vehicle = new Vehicle(number, type);
                    parkingLot.parkVehicle(vehicle);
                    break;

                case 2:
                    System.out.print("Enter vehicle number: ");
                    String removeNumber = sc.nextLine();

                    parkingLot.removeVehicle(removeNumber);
                    break;

                case 3:
                    parkingLot.showAvailableSlots();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}