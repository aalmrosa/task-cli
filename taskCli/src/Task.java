import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;


public class Task {
    private int id;
    private String description;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }
    
    public Task(int id, String description, Status status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void update(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public void update(Status status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public Status getStatus() {
        return this.status;
    }

    public static Task fromJson(String json) {
        json = json.replaceAll("[\"{}]", "");
        Map<String, String> fields = new HashMap<>();
        for (String s : json.split(",")) {
            String[] kv = s.split(":", 2);
            fields.put(kv[0], kv[1]);
        }
        
        try {
            Task task = new Task(
                Integer.parseInt(fields.get("id")),
                fields.get("description"),
                Status.valueOf(fields.get("status").toUpperCase().replace("-", "_")),
                LocalDateTime.parse(fields.get("createdAt")),
                LocalDateTime.parse(fields.get("updatedAt"))
            );
            return task;
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    public String toJson() {
        return "{\"id\":"+this.id+","
            +"\"description\":\""+this.description+"\","
            +"\"status\":\""+this.status.toString().toLowerCase().replace("_", "-")+"\","
            +"\"createdAt\":\""+this.createdAt.truncatedTo(ChronoUnit.SECONDS)+"\","
            +"\"updatedAt\":\""+this.updatedAt.truncatedTo(ChronoUnit.SECONDS)+"\"}";
    }
    
    @Override
    public String toString() {
        return this.toJson();
    }
}