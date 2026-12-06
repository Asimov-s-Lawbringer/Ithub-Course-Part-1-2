package Java_196_hours_main_subject.IteratorsHashesAndEquals;

import java.util.ArrayDeque;
import java.util.Optional;
import java.util.PriorityQueue;

public class TaskManager {
    private ArrayDeque<Task> normalTasks = new ArrayDeque<>();
    private PriorityQueue<Task> urgentTasks = new PriorityQueue<>(Task.taskComparator);


    public PriorityQueue<Task> getUrgentTasks() {
        return urgentTasks;
    }

    public void setUrgentTasks(PriorityQueue<Task> urgentTasks) {
        this.urgentTasks = urgentTasks;
    }

    public ArrayDeque<Task> getNormalTasks() {
        return normalTasks;
    }

    public void setNormalTasks(ArrayDeque<Task> normalTasks) {
        this.normalTasks = normalTasks;
    }

    public void addNormalTask(Task task_to_add){
        if (task_to_add.getPriority() > 0){
            task_to_add.setPriority(0);
        }
        normalTasks.offer(task_to_add);
    }

    public void addUrgentTask(Task urgent_task_to_add){
        if (urgent_task_to_add.getPriority() <= 0){
            urgent_task_to_add.setPriority(1);
        }
        urgentTasks.offer(urgent_task_to_add);
    }

    public Optional<Task> getNextTask(){
        Task internal_task = urgentTasks.poll();

        if (internal_task == null){
            internal_task = normalTasks.poll();
        }

        return Optional.ofNullable(internal_task);
    }
}
