import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Task {
    public static void main(String[] args) {
        File file = new File("tasks.json");
        try {
            file.createNewFile();
        } catch (IOException e) {
            System.out.println("Error creating file");
        }


        // No args
        if (args.length == 0) {
            System.out.println("No arguments provided");
            return;
        }
        final String COMMAND = args[0];
        switch (COMMAND) {
            case "add":
                if(args.length < 2) {
                    System.out.println("Missing task name");
                    return;
                }


                break;
            case "delete":
                break;
            case "list":
                break;
            case "update":
                break;
            case "mark-in-progress":
                break;
            case "mark-done":
                break;
            default:
                System.out.println("Unknown command");
        }
    }

    public static ArrayList fileContent(File file) {
        String content = "";
        try {
            content = Files.readString(file.toPath());
        }catch(IOException e) {
            System.out.println("Error reading file");
        }
        ArrayList<TaskItem> tasks = new ArrayList<>();
        String[] lines = content.split("\n");
        for (int i = 0; i < lines.length;) {
            String line = lines[i].trim();

            if (line.startsWith("\"id\"") && i + 2 < lines.length) {
                int id = Integer.parseInt(valueAfterColon(lines[i]));
                String name = valueAfterColon(lines[i + 1]);
                String status = valueAfterColon(lines[i + 2]);

                tasks.add(new TaskItem(id, name, status));
                i += 3;
            } else {
                i++;
            }
        }
    return new ArrayList<>();

    }
    static String valueAfterColon(String line) {
        String value = line.substring(line.indexOf(':') + 1).trim();

        if (value.endsWith(",")) {
            value = value.substring(0, value.length() - 1).trim();
        }

        if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
        }

        return value;
    }
}
