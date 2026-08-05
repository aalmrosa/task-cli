import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final Path FILE_PATH = Path.of("src/tasks.json");
    private static int idCounter;
    private List<String> loadedJson;

    public FileManager() {
        if (Files.exists(FILE_PATH)) {
            try {
                loadedJson = Files.readAllLines(FILE_PATH);
                if (loadedJson.size()<3) {
                    idCounter=0;
                } else {
                    String line = loadedJson.get(loadedJson.size()-2);
                    String value = line.substring(line.indexOf(":")+1, line.indexOf(","));
                    idCounter = Integer.parseInt(value)+1;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                Files.createFile(FILE_PATH);
                loadedJson = new ArrayList<>();
                loadedJson.add("{\"tasks\":[");
                loadedJson.add("]}");
                Files.write(FILE_PATH, loadedJson);
            } catch (Exception e) {
                throw new RuntimeException();
            }
        }
    }

    public void add(String description) {
        Task task = new Task(idCounter++, description);
        if (loadedJson.size()>2) {
            String previous = loadedJson.get(loadedJson.size()-2);
            loadedJson.set(loadedJson.size()-2, previous + ",");
        }
        this.loadedJson.add(loadedJson.size()-1, task.toJson());
        System.out.println("Task added successfully. (ID "+(idCounter-1)+")");
    }
    
    public void delete(int id) {
        String line = locateById(id);
        if (line.isBlank()) return;
        if (!line.endsWith(",")) {
            String previous = loadedJson.get(loadedJson.indexOf(line)-1);
            loadedJson.set(loadedJson.indexOf(previous), previous.substring(0, previous.length()-1));
        }
        loadedJson.remove(line);
        System.out.println("Task deleted successfully.");
    }

    public void update(int id, String description) {
        String line = locateById(id);
        if (line.isBlank()) return;
        Task task = Task.fromJson(line);
        task.update(description);
        if (line.endsWith(",")) loadedJson.set(loadedJson.indexOf(line), task.toJson().concat(","));
        else loadedJson.set(loadedJson.indexOf(line), task.toJson());
        System.out.println("Task updated successfully.");
    }

    public void update(int id, Status status) {
        String line = locateById(id);
        if (line.isBlank()) return;
        Task task = Task.fromJson(line);
        task.update(status);
        if (line.endsWith(",")) loadedJson.set(loadedJson.indexOf(line), task.toJson().concat(","));
        else loadedJson.set(loadedJson.indexOf(line), task.toJson());
        System.out.println("Task updated successfully.");
    }

    public void listAll() {
        loadedJson.stream()
            .filter(line -> line.startsWith("{\"id\":"))
            .forEach(line -> System.out.println(Task.fromJson(line).toString()));
    }
    public void list(Status status) {
        loadedJson.stream()
            .filter(line -> line.startsWith("{\"id\":"))
            .forEach(line -> {
                Task task = Task.fromJson(line);
                if (task.getStatus()==status) System.out.println(task);
            });
    }

    public void save() {
        try {
            Files.write(FILE_PATH, loadedJson);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    private String locateById(int id) {
        for (String line : loadedJson) {
            if (line.startsWith("{\"id\":"+id)) return line;
        }
        return "";
    }    
}
