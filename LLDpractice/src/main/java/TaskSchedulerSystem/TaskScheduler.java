package TaskSchedulerSystem;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TaskScheduler {
    private PriorityQueue<Task> taskPriorityQueue;
    private TaskExecutor taskExecutor;

    public TaskScheduler(TaskExecutor taskExecutor, PriorityQueue<Task> taskPriorityQueue){
        this.taskExecutor = taskExecutor;
        this.taskPriorityQueue = new PriorityQueue<>(new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t2.getTaskPriority().ordinal() - t1.getTaskPriority().ordinal();
            }
        });
    }

    public void submitTask(Task task){
        taskPriorityQueue.offer(task);
    }

    public void executeNext(){
        if(taskPriorityQueue.isEmpty()){
            System.out.println("Task Queue Empty");
            return;
        }
        Task task = taskPriorityQueue.poll();
        taskExecutor.runTask(task);

    }

    public void executeAll(){
        while(!taskPriorityQueue.isEmpty()) {
            executeNext();
        }
    }

    public int getPendingTasks(){
        return taskPriorityQueue.size();
    }
}
