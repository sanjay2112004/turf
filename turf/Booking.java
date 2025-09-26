public class Booking {
    private int id;
    private int userId;
    private String location;
    private String turfName;
    private String timeSlot;

    public Booking(int id, int userId, String location, String turfName, String timeSlot) {
        this.id = id;
        this.userId = userId;
        this.location = location;
        this.turfName = turfName;
        this.timeSlot = timeSlot;
    }
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }
    public String getLocation() {
        return location;
    }
    public String getTurfName() {
        return turfName;
    }
    public String getTimeSlot() {
        return timeSlot;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public void setTurfName(String turfName) {
        this.turfName = turfName;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String toString() {
        return "Booking ID: " + id
                + " | User ID: " + userId
                + " | Turf: " + turfName
                + " | Location: " + location
                + " | Slot: " + timeSlot;
    }
}