import java.util.Scanner;

public class TaskCli {
    private static FileManager fm;
    public static void main(String[] args) throws Exception {
        fm = new FileManager();
        
        if (args.length < 1) {
            Scanner sc = new Scanner(System.in);
            String input = "";
            while(!input.equalsIgnoreCase("quit")) {
                System.out.print("task-cli ");
                input = sc.nextLine();
                
                if (input.startsWith("add")) args = input.split(" ", 2);
                if (input.startsWith("update")) args = input.split(" ", 3);
                if (!input.contains("\"")) args = input.split(" ");  

                resolve(args);
                fm.save();
            }
            sc.close();
        } else resolve(args);

        fm.save();
    }

    private static void resolve(String[] args) {
        switch(args[0]) {
            case "add" -> {
                add(args[1]);
            }
            case "update" -> {
                update(Integer.parseInt(args[1]), args[2]);
            }
            case "delete" -> {
                delete(Integer.parseInt(args[1]));
            }
            case "mark-in-progress" -> {
                markInProgress(Integer.parseInt(args[1]));
            }
            case "mark-done" -> {
                markDone(Integer.parseInt(args[1]));
            }
            case "list" -> {
                if (args.length > 1) list(args[1]);
                else listAll();
            }
            default -> help();
        }
    }

    private static void add(String description) {
        if (description.startsWith("\"") && description.endsWith("\"")) fm.add(description.replaceAll("\"", ""));
        else help();
    }
    private static void update(int id, String description) {
        if (description.startsWith("\"") && description.endsWith("\"")) fm.update(id, description.replaceAll("\"", ""));
        else help();
    }
    private static void markInProgress(int id) {
        fm.update(id, Status.IN_PROGRESS);   
    }
    private static void markDone(int id) {
        fm.update(id, Status.DONE);
    }
    private static void delete(int id) {
        fm.delete(id);
    }
    private static void listAll() {
        fm.listAll();
    }
    private static void list(String status) {
        fm.list(Status.valueOf(status.toUpperCase().replace("-", "_")));
    }
    private static void help() {
        System.out.println("Invalid operation|argument");
    }
}
