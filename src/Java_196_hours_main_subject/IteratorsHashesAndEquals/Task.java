package Java_196_hours_main_subject.IteratorsHashesAndEquals;

import java.util.Comparator;

public class Task {
    private String name;
    private int priority;

    public static final Comparator<Task> taskComparator = Comparator
            .comparing(Task::getPriority);

    public Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", priority=" + priority +
                '}';
    }
}
