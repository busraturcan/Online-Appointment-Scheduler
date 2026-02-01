class Appointment {
    private String id;
    private String userId;
    private String timeSlotId;
    private String description;

    public Appointment(String id, String userId, String timeSlotId, String description) {
        this.id = id;
        this.userId = userId;
        this.timeSlotId = timeSlotId;
        this.description = description;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getTimeSlotId() { return timeSlotId; }
    public String getDescription() { return description; }

    public String toCSV() {
        return id + "," + userId + "," + timeSlotId + "," + description;
    }
}

