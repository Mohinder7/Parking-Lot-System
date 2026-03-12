import java.util.*;
import java.time.*;

class ParkingLot {

    private List<ParkingSlot> slots = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>();

    private int vehiclesParkedToday = 0;
    private double totalFineCollected = 0;

    public ParkingLot(int totalSlots) {

        for (int i = 1; i <= totalSlots; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public void parkVehicle(Vehicle vehicle) {

        for (ParkingSlot slot : slots) {

            if (!slot.isOccupied()) {

                slot.parkVehicle(vehicle);

                Ticket ticket = new Ticket(vehicle.getVehicleNumber(), slot.getSlotNumber());

                activeTickets.put(vehicle.getVehicleNumber(), ticket);

                vehiclesParkedToday++;

                System.out.println("Vehicle parked at slot: " + slot.getSlotNumber());

                return;
            }
        }

        System.out.println("Parking lot is full!");
    }

    public void removeVehicle(String vehicleNumber) {

        Ticket ticket = activeTickets.get(vehicleNumber);

        if (ticket == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        ticket.setExitTime(LocalDateTime.now());

        long hours = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toHours();

        if (hours == 0) {
            hours = 1;
        }

        double fee = calculateFee(hours);

        totalFineCollected += fee;

        for (ParkingSlot slot : slots) {

            if (slot.getSlotNumber() == ticket.getSlotNumber()) {

                slot.removeVehicle();
                break;
            }
        }

        activeTickets.remove(vehicleNumber);

        System.out.println("Vehicle parked for " + hours + " hours");
        System.out.println("Parking fee: ₹" + fee);
    }

    private double calculateFee(long hours) {

        double fee = 20;

        if (hours > 2) {
            fee += (hours - 2) * 10;
        }

        if (hours > 5) {
            fee += 50;
            System.out.println("Fine applied for long parking!");
        }

        return fee;
    }

    public void showAvailableSlots() {

        System.out.println("\nAvailable Slots:");

        for (ParkingSlot slot : slots) {

            if (!slot.isOccupied()) {

                System.out.println("Slot " + slot.getSlotNumber());
            }
        }
    }

    public void showDailyReport() {

        System.out.println("\n----- DAILY REPORT -----");

        System.out.println("Total vehicles parked today: " + vehiclesParkedToday);

        System.out.println("Total fee/fine collected: ₹" + totalFineCollected);
    }
}