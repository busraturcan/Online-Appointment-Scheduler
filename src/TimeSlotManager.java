import java.io.*;
import java.util.*;

class TimeSlotManager {
    private static final String FILE = "timeslots.csv";
    private List<TimeSlot> timeSlots;

    public TimeSlotManager() {
        timeSlots = new ArrayList<>();
        loadTimeSlots();
    }

    private void loadTimeSlots() {
        try {
            File file = new File(FILE);
            if (!file.exists()) {
                file.createNewFile();
            }
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    TimeSlot ts = new TimeSlot(parts[0], parts[1], parts[2]);
                    ts.setBooked(Boolean.parseBoolean(parts[3]));
                    timeSlots.add(ts);
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Failed to load time slots: " + e.getMessage());
        }
    }

    private void saveTimeSlots() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE));
            for (TimeSlot ts : timeSlots) {
                pw.println(ts.toCSV());
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Failed to save time slots: " + e.getMessage());
        }
    }

    public void addTimeSlot(String startTime, String endTime) {
        String id = "t" + (timeSlots.size() + 1);
        timeSlots.add(new TimeSlot(id, startTime, endTime));
        saveTimeSlots();
    }

    public List<TimeSlot> getAllTimeSlots() {
        return timeSlots;
    }

    public List<TimeSlot> getAvailableTimeSlots() {
        List<TimeSlot> available = new ArrayList<>();
        for (TimeSlot ts : timeSlots) {
            if (!ts.isBooked()) {
                available.add(ts);
            }
        }
        return available;
    }

    public TimeSlot getTimeSlotById(String id) {
        for (TimeSlot ts : timeSlots) {
            if (ts.getId().equals(id)) {
                return ts;
            }
        }
        return null;
    }

    public void updateTimeSlot(TimeSlot ts) {
        saveTimeSlots();
    }
}
