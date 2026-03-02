import java.io.*;

public class TaskManager {

    public static final String FILE_NAME = "task.json";

    public static void initializeFile() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                FileWriter writer = new FileWriter(file);
                writer.write("[]");
                writer.close();
                System.out.println("Created tasks.json file.");
            }
        } catch (IOException e) {
            System.out.println("Error creating file.");
            e.printStackTrace();
        }
    }
}
