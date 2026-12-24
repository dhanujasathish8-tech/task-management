import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Todo implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime deadline;
    private boolean completed;

    public Todo() {
    }

    public Todo(int id, String title, String description,
                LocalDateTime startTime, LocalDateTime deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startTime = startTime;
        this.deadline = deadline;
        this.completed = false;
    }

   
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getDeadline() { return deadline; }
    public boolean isCompleted() { return completed; }

   
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }
    public void setCompleted(boolean completed) { this.completed = completed; }

 
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "ID: " + id
                + " | Title: " + title
                + " | Description: " + description
                + " | Start Time: " + startTime.format(format)
                + " | Deadline: " + deadline.format(format)
                + " | Status: " + (completed ? "Completed" : "Pending");
    }
}
