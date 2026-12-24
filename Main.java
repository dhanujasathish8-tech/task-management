import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private static LocalDateTime readDateTime(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt + " (dd-MM-yyyy HH:mm): ");
            String value = scan.nextLine();

            try {
                return LocalDateTime.parse(value, FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format. Example: 23-12-2026 18:30");
            }
        }
    }

    public static void main(String[] args) {
        TodoService service = new TodoService();
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("\\n========== TODO LIST ==========");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter task ID: ");
                    int id = Integer.parseInt(scan.nextLine());

                    System.out.print("Enter task title: ");
                    String title = scan.nextLine();

                    System.out.print("Enter task description: ");
                    String description = scan.nextLine();

                    LocalDateTime startTime =
                            readDateTime(scan, "Enter start time");
                    LocalDateTime deadline =
                            readDateTime(scan, "Enter deadline");

                    Todo todo = new Todo(id, title, description, startTime, deadline);
                    service.create(todo);
                    break;

                case 2:
                    service.viewAll();
                    break;

                case 3:
                    System.out.print("Enter task ID to update: ");
                    int updateId = Integer.parseInt(scan.nextLine());

                    System.out.print("Enter new title: ");
                    String newTitle = scan.nextLine();

                    System.out.print("Enter new description: ");
                    String newDescription = scan.nextLine();

                    LocalDateTime newStartTime =
                            readDateTime(scan, "Enter new start time");
                    LocalDateTime newDeadline =
                            readDateTime(scan, "Enter new deadline");

                    System.out.print("Is the task completed? (true/false): ");
                    boolean completed = Boolean.parseBoolean(scan.nextLine());

                    service.update(updateId, newTitle, newDescription,
                            newStartTime, newDeadline, completed);
                    break;

                case 4:
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = Integer.parseInt(scan.nextLine());
                    service.delete(deleteId);
                    break;

                case 5:
                    System.out.println("Thank you for using Todo List!");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
