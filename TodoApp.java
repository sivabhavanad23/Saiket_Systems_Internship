import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ─────────────────────────────────────────
// Task Class — represents a single task
// ─────────────────────────────────────────
class Task {
    private String title;
    private String status; // "pending" or "completed"

    // Constructor
    public Task(String title) {
        this.title = title;
        this.status = "pending";
    }

    // Mark task as complete
    public void markComplete() {
        this.status = "completed";
    }

    // Mark task as pending
    public void markPending() {
        this.status = "pending";
    }

    // Check if task is completed
    public boolean isCompleted() {
        return this.status.equals("completed");
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        String marker = isCompleted() ? "[✓]" : "[ ]";
        return marker + " " + title + "  (" + status + ")";
    }
}


// ─────────────────────────────────────────
// TaskManager Class — manages the task list
// ─────────────────────────────────────────
class TaskManager {
    private List<Task> tasks; // Data Structure: ArrayList

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    // Add a new task
    public void addTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("  ✗ Task title cannot be empty.");
            return;
        }
        tasks.add(new Task(title.trim()));
        System.out.println("  ✓ Task added: \"" + title.trim() + "\"");
    }

    // Mark a task as complete by number (1-based)
    public void markComplete(int taskNumber) {
        if (isValidIndex(taskNumber)) {
            Task task = tasks.get(taskNumber - 1);
            if (task.isCompleted()) {
                System.out.println("  ! Task is already completed.");
            } else {
                task.markComplete();
                System.out.println("  ✓ Marked as complete: \"" + task.getTitle() + "\"");
            }
        }
    }

    // Mark a task as pending by number (1-based)
    public void markPending(int taskNumber) {
        if (isValidIndex(taskNumber)) {
            Task task = tasks.get(taskNumber - 1);
            if (!task.isCompleted()) {
                System.out.println("  ! Task is already pending.");
            } else {
                task.markPending();
                System.out.println("  ✓ Marked as pending: \"" + task.getTitle() + "\"");
            }
        }
    }

    // Delete a task by number (1-based)
    public void deleteTask(int taskNumber) {
        if (isValidIndex(taskNumber)) {
            Task removed = tasks.remove(taskNumber - 1);
            System.out.println("  ✓ Deleted: \"" + removed.getTitle() + "\"");
        }
    }

    // Display all tasks
    public void displayAll() {
        displayTasks(tasks, "All Tasks");
    }

    // Display only pending tasks
    public void displayPending() {
        List<Task> pending = new ArrayList<>();
        for (Task t : tasks) {
            if (!t.isCompleted()) pending.add(t);
        }
        displayTasks(pending, "Pending Tasks");
    }

    // Display only completed tasks
    public void displayCompleted() {
        List<Task> completed = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isCompleted()) completed.add(t);
        }
        displayTasks(completed, "Completed Tasks");
    }

    // Display stats
    public void displayStats() {
        int total = tasks.size();
        int done = 0;
        for (Task t : tasks) {
            if (t.isCompleted()) done++;
        }
        int pending = total - done;
        System.out.println("\n  ── Stats ──────────────────────");
        System.out.println("  Total   : " + total);
        System.out.println("  Done    : " + done);
        System.out.println("  Pending : " + pending);
        if (total > 0) {
            int pct = (done * 100) / total;
            System.out.println("  Progress: " + pct + "%");
        }
        System.out.println("  ────────────────────────────────");
    }

    // Helper: display a filtered list with a heading
    private void displayTasks(List<Task> list, String heading) {
        System.out.println("\n  ── " + heading + " (" + list.size() + ") ──");
        if (list.isEmpty()) {
            System.out.println("  (no tasks)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + list.get(i));
            }
        }
        System.out.println();
    }

    // Helper: validate task number
    private boolean isValidIndex(int taskNumber) {
        if (tasks.isEmpty()) {
            System.out.println("  ✗ No tasks available.");
            return false;
        }
        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("  ✗ Invalid task number. Enter 1 to " + tasks.size() + ".");
            return false;
        }
        return true;
    }

    public int size() {
        return tasks.size();
    }
}


// ─────────────────────────────────────────
// Main Class — runs the CLI application
// ─────────────────────────────────────────
public class TodoApp {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      Java To-Do List App     ║");
        System.out.println("╚══════════════════════════════╝");

        // Seed some sample tasks
        manager.addTask("Design database schema");
        manager.addTask("Write unit tests");
        manager.addTask("Review pull requests");
        manager.markComplete(1);

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("  Enter choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.print("  Task title: ");
                    String title = scanner.nextLine();
                    manager.addTask(title);
                    break;

                case "2":
                    manager.displayAll();
                    System.out.print("  Task number to complete: ");
                    manager.markComplete(readInt(scanner));
                    break;

                case "3":
                    manager.displayAll();
                    System.out.print("  Task number to mark pending: ");
                    manager.markPending(readInt(scanner));
                    break;

                case "4":
                    manager.displayAll();
                    System.out.print("  Task number to delete: ");
                    manager.deleteTask(readInt(scanner));
                    break;

                case "5":
                    manager.displayAll();
                    break;

                case "6":
                    manager.displayPending();
                    break;

                case "7":
                    manager.displayCompleted();
                    break;

                case "8":
                    manager.displayStats();
                    break;

                case "9":
                    System.out.println("\n  Goodbye!\n");
                    running = false;
                    break;

                default:
                    System.out.println("  ✗ Invalid option. Try 1–9.");
            }
        }

        scanner.close();
    }

    // Print the menu
    private static void printMenu() {
        System.out.println("\n  ┌─────────────────────────────┐");
        System.out.println("  │  1. Add task                 │");
        System.out.println("  │  2. Mark task complete       │");
        System.out.println("  │  3. Mark task pending        │");
        System.out.println("  │  4. Delete task              │");
        System.out.println("  │  5. View all tasks           │");
        System.out.println("  │  6. View pending tasks       │");
        System.out.println("  │  7. View completed tasks     │");
        System.out.println("  │  8. Show stats               │");
        System.out.println("  │  9. Exit                     │");
        System.out.println("  └─────────────────────────────┘");
    }

    // Safe integer reader
    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}