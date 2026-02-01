import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

class AdminUI {
    private Scanner scanner;
    private TimeSlotManager timeSlotManager;
    private AppointmentManager appointmentManager;
    private UserManager userManager;

    public AdminUI(Scanner scanner, TimeSlotManager tsm, AppointmentManager am, UserManager um) {
        this.scanner = scanner;
        this.timeSlotManager = tsm;
        this.appointmentManager = am;
        this.userManager = um;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Add Time Slot");
            System.out.println("2. List Time Slots");
            System.out.println("3. List All Appointments");
            System.out.println("4. Delete Appointment");
            System.out.println("5. Register New User");
            System.out.println("6. List All Users");
            System.out.println("7. Logout");
            System.out.print("Choice: ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Please try again. ");
                scanner.nextLine();
                continue;
            }


            switch (choice) {
                case 1:
                    addTimeSlot();
                    break;
                case 2:
                    listTimeSlots();
                    break;
                case 3:
                    listAllAppointments();
                    break;
                case 4:
                    deleteAppointment();
                    break;
                case 5:
                    registerUser();
                    break;
                case 6:
                    listAllUsers();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addTimeSlot() {
        System.out.print("Start time (e.g. 2025-01-20 13:00): ");
        String start = scanner.nextLine();
        System.out.print("End time (e.g. 2025-01-20 14:00): ");
        String end = scanner.nextLine();
        timeSlotManager.addTimeSlot(start, end);
        System.out.println("Time slot added successfully!");
    }

    private void listTimeSlots() {
        List<TimeSlot> slots = timeSlotManager.getAllTimeSlots();
        System.out.println("\n=== ALL TIME SLOTS ===");
        for (int i = 0; i < slots.size(); i++) {
            System.out.println((i + 1) + ") " + slots.get(i));
        }
    }

    private void listAllAppointments() {
        List<Appointment> apps = appointmentManager.getAllAppointments();
        System.out.println("\n=== ALL APPOINTMENTS ===");
        for (int i = 0; i < apps.size(); i++) {
            TimeSlot ts = timeSlotManager.getTimeSlotById(apps.get(i).getTimeSlotId());
            System.out.println(
                    "ID: " + apps.get(i).getId() +
                            " | User: " + apps.get(i).getUserId() +
                            " | Time: " + (ts != null ? ts : "Unknown") +
                            " | Description: " + apps.get(i).getDescription()
            );
        }
    }

    private void deleteAppointment() {
        System.out.print("Appointment ID to delete: ");
        String id = scanner.nextLine();
        if (appointmentManager.deleteAppointment(id)) {
            System.out.println("Appointment deleted successfully!");
        } else {
            System.out.println("Appointment not found!");
        }
    }

    private void registerUser() {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        if (userManager.usernameExists(username)) {
            System.out.println("This username already exists!");
            return;
        }

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Role (ADMIN/USER): ");
        String role = scanner.nextLine().toUpperCase();

        if (!role.equals("ADMIN") && !role.equals("USER")) {
            System.out.println("Invalid role. Please try again.");
            return;
        }

        userManager.register(username, password, role);
        System.out.println("User created successfully!");
    }





    private void listAllUsers() {
        List<User> users = userManager.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("There are no users!");
        } else {
            for (User user : users) {
                System.out.println(user.getId() + " " + user.getUsername());
            }
        }
    }
}
