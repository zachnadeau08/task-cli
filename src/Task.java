import java.io.File;
import java.io.IOException;

public class Task {
    static void main(String[] args) {
        File file = new File("tasks.json");
        try {
            file.createNewFile();
        } catch (IOException e) {
            System.out.println("Error creating file");
        }

        //no args
        if(args.length == 0){
            System.out.println("No arguments provided");
            return;
        }

        final String COMMAND = args[0];
        switch (COMMAND) {
            case "add":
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
}
