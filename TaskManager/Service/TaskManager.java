package Service;

import Enums.Priority;
import Enums.Status;
import Model.Task;
import Model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManager {
    static TaskManager instance;

    private final Map<String, List<Task>> userToTask = new HashMap<String, List<Task>>();
    private List<User> users = new ArrayList<User>();

    private TaskManager(){

    }
    public static TaskManager getInstance() {
        if(instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }

    public void createTask(int id, String title, String desc, LocalDate dueDate, Priority priority, Status status, String username) {
        Task task = new Task(id, title, desc, dueDate, priority, status);
        if(userToTask.containsKey(username)) {
            userToTask.get(username).add(task);
        }else{
            List<Task> tasks = new ArrayList<>();
            tasks.add(task);
            userToTask.put(username, tasks);
        }
        System.out.println("Task assigned to "+ username);
    }

    public void updateTask(int id, String title, String desc, LocalDate dueDate, Priority priority, Status status, String username) {
        List<Task> taskToUpdate = userToTask.get(username);
        for (Task task: taskToUpdate) {
            if(task.getId() == id){
                task.setAll(id, title, desc, dueDate, priority, status);
            }
        }
        System.out.println("Task Updated!!");
    }

}
