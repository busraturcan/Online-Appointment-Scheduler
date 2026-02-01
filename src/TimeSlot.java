class TimeSlot {
    private String id;
    private String startTime;
    private String endTime;
    private boolean isBooked;

    public TimeSlot(String id, String startTime, String endTime) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = false;
    }

    public String getId() { return id; }

    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public String toCSV() {
        return id + "," + startTime + "," + endTime + "," + isBooked;
    }

    @Override
    public String toString() {
        return startTime + " - " + endTime + (isBooked ? " (Booked)" : " (Avaliable)");
    }
}

