import java.io.*;
import java.util.*;

class AppointmentManager {
    private static final String FILE = "appointments.csv";
    private List<Appointment> appointments;
    private TimeSlotManager timeSlotManager;

    public AppointmentManager(TimeSlotManager timeSlotManager) {
        this.timeSlotManager = timeSlotManager;
        appointments = new ArrayList<>();
        loadAppointments();
    }

    private void loadAppointments() {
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
                    appointments.add(new Appointment(parts[0], parts[1], parts[2], parts[3]));
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Failed to load appointments: " + e.getMessage());
        }
    }

    private void saveAppointments() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE));
            for (Appointment a : appointments) {
                pw.println(a.toCSV());
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Failed to save appointments: " + e.getMessage());
        }
    }

    public boolean createAppointment(String userId, String timeSlotId, String description) {
        TimeSlot ts = timeSlotManager.getTimeSlotById(timeSlotId);
        if (ts != null && !ts.isBooked()) {
            String id = "a" + (appointments.size() + 1);
            appointments.add(new Appointment(id, userId, timeSlotId, description));
            ts.setBooked(true);
            timeSlotManager.updateTimeSlot(ts);
            saveAppointments();
            return true;
        }
        return false;
    }

    public List<Appointment> getAppointmentsByUser(String userId) {
        List<Appointment> userApps = new ArrayList<>();
        for (Appointment a : appointments) {
            if (a.getUserId().equals(userId)) {
                userApps.add(a);
            }
        }
        return userApps;
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    public boolean deleteAppointment(String appointmentId) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getId().equals(appointmentId)) {
                Appointment app = appointments.get(i);
                TimeSlot ts = timeSlotManager.getTimeSlotById(app.getTimeSlotId());
                if (ts != null) {
                    ts.setBooked(false);
                    timeSlotManager.updateTimeSlot(ts);
                }
                appointments.remove(i);
                saveAppointments();
                return true;
            }
        }
        return false;
    }
}
