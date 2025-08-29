package service;

import java.io.*;
import java.util.HashMap;

public class LearnService {
    private static final String FILE_PATH = new File("src/learned_clean.txt").getAbsolutePath();
    private static final HashMap<String, String> learnedData = new HashMap<>();

    static {
        loadLearnedData();
    }

    private static void loadLearnedData() {
        learnedData.clear();

        File file = new File(FILE_PATH);
        System.out.println("📂 Checking file: " + file.getAbsolutePath());

        if (!file.exists()) {
            System.out.println("❌ File does not exist!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("✅ File found. Loading data...");

            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                if (line.contains("?:")) {
                    String[] parts = line.split("\\?:", 2);
                    if (parts.length == 2) {
                        String question = parts[0].trim().toLowerCase();
                        String answer = parts[1].trim();
                        learnedData.put(question, answer);
                        count++;
                    }
                }
            }

            System.out.println("✅ Loaded " + count + " question-answer pairs.");
        } catch (IOException e) {
            System.out.println("❌ Failed to load learned data:");
            e.printStackTrace();
        }
    }

    public static void learnNewAnswer(String question, String answer) {
        String formatted = question.trim().toLowerCase() + "?: " + answer.trim();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(formatted);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("❌ Failed to save learned answer:");
            e.printStackTrace();
        }

        learnedData.put(question.trim().toLowerCase(), answer.trim());
    }

    public static String getLearnedAnswer(String question) {
        String cleaned = question.trim().toLowerCase().replace("?", "");

        for (String key : learnedData.keySet()) {
            String cleanKey = key.toLowerCase().replace("?", "");
            if (cleanKey.equals(cleaned)) {
                return learnedData.get(key);
            }
        }

        return "I'm still learning. You can teach me!";
    }
}
