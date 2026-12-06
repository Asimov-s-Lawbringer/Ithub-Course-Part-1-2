package Java_196_hours_main_subject.Lambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> list_of_employee = new ArrayList<>();
        Employee Bob = new Employee("Bob",27,200);
        Employee Charlie = new Employee("Charlie",20,40000);
        Employee Freddy = new Employee("Freddy",31,5000);
        list_of_employee.add(Bob);
        list_of_employee.add(Charlie);
        list_of_employee.add(Freddy);

        Comparator<Employee> compare_engine = (slave1, slave2) -> Double.compare(slave1.salary,slave2.salary);
        list_of_employee.sort(compare_engine.reversed());
        System.out.println(list_of_employee);

        LambdaFunctions.emploCheck(list_of_employee,(employee -> employee.age > 30));
    }
}
