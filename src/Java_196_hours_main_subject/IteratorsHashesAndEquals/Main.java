package Java_196_hours_main_subject.IteratorsHashesAndEquals;

import java.util.*;

public class Main {
    public static void main(String[] args) {
//        List<Student> students = new ArrayList<>(List.of(
//           new Student("Bob",20,4.9,"B2"),
//           new Student("Bobby",25,3.9,"B1"),
//           new Student("Bobus",19,4.5,"A2"),
//           new Student("Bob Mk II",59,2.5,"A2")
//        ));
//        Comparator<Student> studentComparator = Comparator
//                .comparing(Student::getGroup,Comparator.nullsLast(Comparator.naturalOrder()))
//                .thenComparing(Student::getAverageGrade,Comparator.reverseOrder())
//                .thenComparing(Student::getAge)
//                .thenComparing(Student::getName);
//
//
//        students.sort(studentComparator);
//        students.forEach(System.out::println);

        Task task1 = new Task("Прочитать Джаво",1);
        Task task2 = new Task("Понять Джаво",2);
        Task task3 = new Task("Поесть хлеб",3);

        TaskManager manager = new TaskManager();

        manager.addNormalTask(task1);
        manager.addUrgentTask(task2);
        manager.addUrgentTask(task3);

        Optional<Task> nextTaskContainer = manager.getNextTask();

        while(nextTaskContainer.isPresent()){
            Task currentNextTask = nextTaskContainer.get();
            System.out.println("Следующая задача: " + currentNextTask);
            nextTaskContainer = manager.getNextTask();
        }

    }

}
