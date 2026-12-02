import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;


public class Task {
    public static void main(String[] args) {
        File file = new File("tasks.json");
        try {
            file.createNewFile();
        } catch (IOException e) {
            System.out.println("Error creating file");
            return;
        }
        ArrayList<TaskItem> tasks = fileInit(file);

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
                if(args.length < 2) {
                    System.out.println("Missing task id");
                    return;
                }
                int id = Integer.parseInt(args[1]);
                int index = 0;
                boolean idOk = false;
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getId() == id) {
                        index = i;
                        break;
                    }
                }
                if(!idOk) {
                    System.out.println("Invalid task id");
                    tasks.remove(index);
                    return;
                }


                break;
            case "list":
                System.out.println("==== TASK LIST ====");
                for(TaskItem task : tasks) {
                    System.out.println(task.id + " " + task.name + " " + task.status);
                }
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

        saveTask(tasks, file);
    }

    public static ArrayList<TaskItem> fileInit(File file) {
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
    return tasks;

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
    // save tasks in json file
    public static void saveTask(ArrayList<TaskItem> tasks, File file) {
        String taskJson = "[\n";
        for (int i = 0; i < tasks.size(); i++) {
            TaskItem task = tasks.get(i);

            taskJson = taskJson + "  {\n"
                    + "    \"id\": " + task.id + ",\n"
                    + "    \"name\": \"" + task.name + "\",\n"
                    + "    \"status\": \"" + task.status + "\"\n"
                    + "  }";

            if (i < tasks.size() - 1) {
                taskJson = taskJson + ",";
            }

            taskJson = taskJson + "\n";
        }

        taskJson = taskJson + "]";
        try {
            Files.writeString(file.toPath(), taskJson);
        } catch (IOException e) {}

    }
}
