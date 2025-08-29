package service;


import java.io.*;
import java.util.HashMap;

public class UserAuthService {

    private static final String FILE_NAME = "users.txt";
    private static HashMap<String, String> users = new HashMap<>();


    static {
        loadUsers();
    }

    private static void loadUsers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println(" No existing users.txt — starting fresh.");
        }
    }

    private static void saveUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String username : users.keySet()) {
                writer.write(username + ":" + users.get(username));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println(" Error saving users.txt");
        }
    }

    public static boolean register(String username, String password) {
        if (users.containsKey(username)) {
            return false; // Already exists
        }
        users.put(username, password);
        saveUsers(); // 💾 Save after registering
        return true;
    }

    public static boolean login(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}

