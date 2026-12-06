package Java_196_hours_main_subject.Debug;

public class PriorityTask extends Task{
    private Priorities task_priority_level;
    public PriorityTask(String label_of_task, String description_of_task, Task_Statuses taskStatus,Priorities tsk_prior_lvl,int task_id) {
        super(label_of_task, description_of_task, taskStatus,task_id);
        this.task_priority_level = tsk_prior_lvl;
    }

    @Override
    public String toString() {
        return "PriorityTask{" +
                "task_priority_level=" + task_priority_level +
                '}';
    }

    @Override
    public int compareTo(Task otherTask) {
        PriorityTask target_task = (PriorityTask) otherTask;
        return Integer.compare(this.task_priority_level.getValue(), target_task.getTask_priority_level().getValue());
    }

    public Priorities getTask_priority_level() {
        return task_priority_level;
    }

    public void setTask_priority_level(Priorities task_priority_level) {
        this.task_priority_level = task_priority_level;
    }

    // TODO КТ4,КТ1
}
