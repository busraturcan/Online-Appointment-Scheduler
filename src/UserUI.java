import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

class UserUI {
    private Scanner scanner;
    private TimeSlotManager timeSlotManager;
    private AppointmentManager appointmentManager;
    private User currentUser;


    public UserUI(Scanner scanner, TimeSlotManager tsm, AppointmentManager am, User user) {
        this.scanner = scanner;
        this.timeSlotManager = tsm;
        this.appointmentManager = am;
        this.currentUser = user;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n=== USER MENU ===");
            System.out.println("1. Create Appointment");
            System.out.println("2. List My Appointments");
            System.out.println("3. Update Appointment");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Logout");
            System.out.print("Choice: ");

            int choice =-1;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please try again. ");
                scanner.nextLine();
                continue;
            }




            switch (choice) {
                case 1: createAppointment(); break;
                case 2: listMyAppointments(); break;
                case 3: updateAppointment(); break;
                case 4: cancelAppointment(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void createAppointment() {
        List<TimeSlot> available = timeSlotManager.getAvailableTimeSlots();
        if (available.isEmpty()) {
            System.out.println("No available time slots!");
            return;
        }

        System.out.println("\n=== AVAILABLE TIME SLOTS ===");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ") " + available.get(i));
        }

        System.out.print("Select (number): ");
        int choice = -1;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid choice. Please try again. ");
            scanner.nextLine();
            createAppointment();
            return;
        }


        if (choice < 1 || choice > available.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.print("Appointment description: ");
        String desc = scanner.nextLine();


        TimeSlot selected = available.get(choice - 1);
        if (appointmentManager.createAppointment(currentUser.getId(), selected.getId(), desc)) {
            System.out.println("Appointment created successfully!");
        } else {
            System.out.println("Failed to create appointment!");
        }
    }

    private void listMyAppointments() {
        List<Appointment> myApps = appointmentManager.getAppointmentsByUser(currentUser.getId());
        System.out.println("\n=== MY APPOINTMENTS ===");
        for (Appointment a : myApps) {
            TimeSlot ts = timeSlotManager.getTimeSlotById(a.getTimeSlotId());
            System.out.println(
                    "ID: " + a.getId() +
                            " | Time: " + (ts != null ? ts : "Unknown") +
                            " | Description: " + a.getDescription()
            );
        }
    }

    private void updateAppointment() {
        List<Appointment> myApps = appointmentManager.getAppointmentsByUser(currentUser.getId());

        if (myApps.isEmpty()) {
            System.out.println("You have no appointments to update.");
            return;
        }

        System.out.println("\n=== MY APPOINTMENTS ===");
        for (int i = 0; i < myApps.size(); i++) {
            Appointment a = myApps.get(i);
            TimeSlot ts = timeSlotManager.getTimeSlotById(a.getTimeSlotId());
            System.out.println(
                    (i + 1) + ") ID: " + a.getId() +
                            " | Time: " + (ts != null ? ts : "Unknown") +
                            " | Description: " + a.getDescription()
            );
        }

        System.out.print("Choose an appointment to update : ");
        int choice = -1;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid choice. Please try again. ");
            scanner.nextLine();
            updateAppointment();
            return;
        }


        if (choice < 1 || choice > myApps.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        Appointment oldApp = myApps.get(choice-1);

        System.out.print("Are you sure you want to update this (" +myApps.get(choice-1).getId() +") appointment? (yes/no): ");
        String answer = scanner.nextLine();

        if (!answer.equalsIgnoreCase("yes")) {
            System.out.println("Update cancelled.");
            return;
        }

        appointmentManager.deleteAppointment(oldApp.getId());
        createAppointment();

        System.out.println("Appointment updated successfully!");
    }

    private void cancelAppointment() {
        List<Appointment> myApps = appointmentManager.getAppointmentsByUser(currentUser.getId());

        if (myApps.isEmpty()) {
            System.out.println("You have no appointments to cancel.");
            return;
        }

        System.out.println("\n=== MY APPOINTMENTS ===");
        for (int i = 0; i < myApps.size(); i++) {
            Appointment a = myApps.get(i);
            TimeSlot ts = timeSlotManager.getTimeSlotById(a.getTimeSlotId());
            System.out.println(
                    (i + 1) + ") ID: " + a.getId() +
                            " | Time: " + (ts != null ? ts : "Unknown") +
                            " | Description: " + a.getDescription()
            );
        }

        System.out.print("Choose an appointment to cancel: ");
        int choice = -1;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid choice. Please try again. ");
            scanner.nextLine();
            cancelAppointment();
            return;
        }


        if (choice < 1 || choice > myApps.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        Appointment app = myApps.get(choice-1);

        System.out.print("Are you sure you want to cancel this (" +myApps.get(choice-1).getId() + ") appointment? (yes/no): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            appointmentManager.deleteAppointment(app.getId());
            System.out.println("Appointment cancelled successfully!");
        } else {
            System.out.println("Cancellation aborted.");
        }
    }


}
