package Java_196_hours_main_subject.Debug;

import java.util.Objects;

public class Task implements Comparable<Task>{
    private int task_id;
    private String label_of_task;
    private String description_of_task;
    private Task_Statuses taskStatus;

    public Task(String label_of_task, String description_of_task, Task_Statuses taskStatus, int task_id) {
        this.label_of_task = label_of_task;
        this.description_of_task = description_of_task;
        this.taskStatus = taskStatus;
        this.task_id = task_id;
    }


    public String getLabel_of_task() {
        return label_of_task;
    }

    public void setLabel_of_task(String label_of_task) {
        this.label_of_task = label_of_task;
    }

    public String getDescription_of_task() {
        return description_of_task;
    }

    public void setDescription_of_task(String description_of_task) {
        this.description_of_task = description_of_task;
    }

    public Task_Statuses getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(Task_Statuses taskStatus) {
        this.taskStatus = taskStatus;
    }

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }


        @Override
        public boolean equals(Object o) {
            if (o == null || this.getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return this.task_id == task.task_id;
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
