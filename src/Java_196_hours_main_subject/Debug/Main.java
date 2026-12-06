package Java_196_hours_main_subject.Debug;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        TaskManager new_taskmanagaer = new TaskManager();
        Task newtask = new Task("Дописать калькулятор","Сделано!",Task_Statuses.COMPLETED,1);
        Task newtask2 = new Task("Доделать эту КТ","В работе",Task_Statuses.PENDING,2);
        PriorityTask newprioritytask1 = new PriorityTask("Доделать эту кт быстрее","Быстрее..",Task_Statuses.PENDING,Priorities.HIGH,1);
        ImmutableTask mewimutabletask1 = new ImmutableTask("Доделать эту КТ","В работе",Task_Statuses.PENDING,1);

        new_taskmanagaer.addTask(newtask);
        new_taskmanagaer.addTask(newtask2);
        new_taskmanagaer.addTask(newprioritytask1);
        new_taskmanagaer.changeTaskStatus(newtask2,Task_Statuses.COMPLETED);
        new_taskmanagaer.saveTasks();
        new_taskmanagaer.loadTasks();

    }
}
