package Model;

import Enums.Priority;
import Enums.Status;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Priority priority;
    private Status status;

    public Task(int id, String title, String description, LocalDate dueDate, Priority priority, Status status) {
        this.id = id;
        this.description = description;
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }

    public void setAll(int id, String title, String description, LocalDate dueDate, Priority priority, Status status){
        this.id = id;
        this.description = description;
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }
    public int getId(){
        return this.id;
    }
}
