import java.io.*;
import java.util.*;

class UserManager {
    private static final String FILE = "users.csv";
    private List<User> users;

    public UserManager() {
        users = new ArrayList<>();
        loadUsers();
    }

    private void loadUsers() {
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
                    users.add(new User(parts[0], parts[1], parts[2], parts[3]));
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Failed to load users: " + e.getMessage());
        }
    }

    private void saveUsers() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE));
            for (User u : users) {
                pw.println(u.toCSV());
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Failed to save users: " + e.getMessage());
        }
    }

    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }


    public boolean usernameExists(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }


    public boolean register(String username, String password, String role) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return false;
            }
        }
        String id = "u" + (users.size() + 1);
        users.add(new User(id, username, password, role));
        saveUsers();
        return true;
    }

    public List<User> getAllUsers() {
        return users;
    }
}
