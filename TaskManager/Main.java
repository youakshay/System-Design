import Enums.Priority;
import Enums.Status;
import Service.TaskManager;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = TaskManager.getInstance();

        taskManager.createTask(1, "Add submit button",
                "Make it look cool",
                LocalDate.now(),
                Priority.HIGH,
                Status.PENDING,
                "akshay");
    }
}
