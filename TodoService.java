import java.time.LocalDateTime;
import java.util.List;

public class TodoService {
    private final FileRepository repo = new FileRepository();


    public void create(Todo todo) {
        List<Todo> todos = repo.load();

        for (Todo existing : todos) {
            if (existing.getId() == todo.getId()) {
                System.out.println("Task ID already exists.");
                return;
            }
        }

        if (todo.getDeadline().isBefore(todo.getStartTime())) {
            System.out.println("Deadline cannot be earlier than start time.");
            return;
        }

        todos.add(todo);
        repo.save(todos);
        System.out.println("Task created successfully.");
    }

    
    public void viewAll() {
        List<Todo> todos = repo.load();

        if (todos.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Todo todo : todos) {
            System.out.println(todo);
        }
    }


    public void update(int id, String newTitle, String newDescription,
                       LocalDateTime newStartTime, LocalDateTime newDeadline,
                       boolean completed) {
        List<Todo> todos = repo.load();

        if (newDeadline.isBefore(newStartTime)) {
            System.out.println("Deadline cannot be earlier than start time.");
            return;
        }

        for (Todo todo : todos) {
            if (todo.getId() == id) {
                todo.setTitle(newTitle);
                todo.setDescription(newDescription);
                todo.setStartTime(newStartTime);
                todo.setDeadline(newDeadline);
                todo.setCompleted(completed);
                repo.save(todos);
                System.out.println("Task updated successfully.");
                return;
            }
        }

        System.out.println("Task ID does not exist.");
    }


    public void delete(int id) {
        List<Todo> todos = repo.load();
        boolean removed = todos.removeIf(todo -> todo.getId() == id);

        if (removed) {
            repo.save(todos);
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task ID does not exist.");
        }
    }
}
