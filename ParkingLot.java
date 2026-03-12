import java.util.*;

class ParkingLot {

    private List<ParkingSlot> slots = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>();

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

                System.out.println("Vehicle parked at slot: " + slot.getSlotNumber());
                return;
            }
        }

        System.out.println("Parking lot is full");
    }

    public void removeVehicle(String vehicleNumber) {

        Ticket ticket = activeTickets.get(vehicleNumber);

        if (ticket == null) {
            System.out.println("Vehicle not found");
            return;
        }

        for (ParkingSlot slot : slots) {
            if (slot.getSlotNumber() == ticket.getSlotNumber()) {
                slot.removeVehicle();
                break;
            }
        }

        activeTickets.remove(vehicleNumber);
        System.out.println("Vehicle removed from slot " + ticket.getSlotNumber());
    }

    public void showAvailableSlots() {
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                System.out.println("Slot " + slot.getSlotNumber() + " is available");
            }
        }
    }
}