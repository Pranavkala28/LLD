package TaskSchedulerSystem;

public class EmailTask extends Task{
    private String receiver;
    private String message;

    public EmailTask(String taskName, TaskPriority taskPriority, String receiver, String message){
        super(taskName, taskPriority);
        this.receiver = receiver;
        this.message = message;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public void execute() {
        System.out.println("Email sent to "+receiver+" message : "+message);
    }
}
