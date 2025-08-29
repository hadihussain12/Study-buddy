package service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FeedbackService {

    private static final String FILE_NAME = "feedback.txt";

    static {
        createFileIfMissing();
    }

    private static void createFileIfMissing() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("Created new feedback.txt file.");
            } catch (IOException e) {
                System.out.println("Could not create feedback.txt");
                e.printStackTrace();
            }
        }
    }

    public static void saveFeedback(String question, String answer, boolean isHelpful) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write("Q: " + question + "\n");
            writer.write("A: " + answer + "\n");
            writer.write("Feedback: " + (isHelpful ? "Helpful" : "Not Helpful") + "\n");
            writer.write("---\n");
        } catch (IOException e) {
            System.out.println("Could not save feedback.");
            e.printStackTrace();
        }
    }
}
