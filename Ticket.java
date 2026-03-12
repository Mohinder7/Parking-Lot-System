import java.time.LocalDateTime;

class Ticket {

    private String vehicleNumber;
    private int slotNumber;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket(String vehicleNumber, int slotNumber) {
        this.vehicleNumber = vehicleNumber;
        this.slotNumber = slotNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }
}