package TaskSchedulerSystem;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Task {
    private String taskID;
    private String taskName;
    private TaskPriority taskPriority;
    private TaskStatus taskStatus;
    private LocalDateTime createdAt;

    public Task(String taskName, TaskPriority taskPriority){
        this.taskName = taskName;
        this.taskPriority = taskPriority;
        this.taskID = UUID.randomUUID().toString();
        this.taskStatus = TaskStatus.WAITING;
        this.createdAt = LocalDateTime.now();
    }

    public String getTaskID() {
        return taskID;
    }

    public String getTaskName() {
        return taskName;
    }

    public TaskPriority getTaskPriority() {
        return taskPriority;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus){
        this.taskStatus = taskStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public abstract void execute();
}
