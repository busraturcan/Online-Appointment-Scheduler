import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserManager userManager = new UserManager();
        TimeSlotManager timeSlotManager = new TimeSlotManager();
        AppointmentManager appointmentManager = new AppointmentManager(timeSlotManager);

        while (true) {
            System.out.println("\n=== APPOINTMENT SYSTEM ===");
            System.out.println("1. Log in");
            System.out.println("2. Sign up");
            System.out.println("3. Exit");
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

            if (choice == 3) {
                System.out.println("Logged out of the system.");
                break;
            }

            if (choice == 2) {
                System.out.print("Username: ");
                String username = scanner.nextLine();

                if (userManager.usernameExists(username)) {
                    System.out.println("This username is already taken!");
                    continue;
                }

                System.out.print("Password: ");
                String password = scanner.nextLine();

                userManager.register(username, password, "USER");
                System.out.println("Registration successful! You can now log in.");
                continue;
            }


            if (choice == 1) {
                System.out.print("Username: ");
                String username = scanner.nextLine();
                System.out.print("Password: ");
                String password = scanner.nextLine();

                User user = userManager.login(username, password);
                if (user == null) {
                    System.out.println("Login failed!");
                    continue;
                }

                System.out.println("Welcome, " + user.getUsername() + "!");

                if (user.getRole().equals("ADMIN")) {
                    AdminUI adminUI = new AdminUI(scanner, timeSlotManager, appointmentManager, userManager);
                    adminUI.showMenu();
                } else {
                    UserUI userUI = new UserUI(scanner, timeSlotManager, appointmentManager, user);
                    userUI.showMenu();
                }
            }
        }

        scanner.close();
    }
}
