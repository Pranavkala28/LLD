package TaskSchedulerSystem;

public class TaskExecutor {
    public void runTask(Task task){
        try{
            task.setTaskStatus(TaskStatus.RUNNING);
            task.execute();
            task.setTaskStatus(TaskStatus.COMPLETED);
        }catch(Exception e){
            task.setTaskStatus(TaskStatus.FAILED);
            System.out.println("Task failed"+ e.getMessage());
        }
    }
}
