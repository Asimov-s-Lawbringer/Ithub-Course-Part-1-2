package Java_196_hours_main_subject.Debug;

import java.util.Objects;

public class ImmutableTask implements Comparable<Task>{
    private final int task_id;
    private final String label_of_task;
    private final String description_of_task;
    private final Task_Statuses taskStatus;

    public ImmutableTask(String label_of_task, String description_of_task, Task_Statuses taskStatus, int task_id) {
        this.label_of_task = label_of_task;
        this.description_of_task = description_of_task;
        this.taskStatus = taskStatus;
        this.task_id = task_id;
    }


    public String getLabel_of_task() {
        return label_of_task;
    }

//    public void setLabel_of_task(String label_of_task) {
//        this.label_of_task = label_of_task;
//    }

    public String getDescription_of_task() {
        return description_of_task;
    }

//    public void setDescription_of_task(String description_of_task) {
//        this.description_of_task = description_of_task;
//    }

    public Task_Statuses getTaskStatus() {
        return taskStatus;
    }

//    public void setTaskStatus(Task_Statuses taskStatus) {
//        this.taskStatus = taskStatus;
//    } Недоступно теперь в связи с неизменяемостью

    public int getTask_id() {
        return task_id;
    }

//    public void setTask_id(int task_id) {
//        this.task_id = task_id;
//    }


    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return this.task_id == task.getTask_id();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(task_id);
    }

    @Override
    public String toString() {
        return "Task{" +
                "task_id=" + task_id +
                ", label_of_task='" + label_of_task + '\'' +
                ", description_of_task='" + description_of_task + '\'' +
                ", taskStatus=" + taskStatus +
                '}';
    }

    @Override
    public int compareTo(Task task) {
        return 0;
    }
}
