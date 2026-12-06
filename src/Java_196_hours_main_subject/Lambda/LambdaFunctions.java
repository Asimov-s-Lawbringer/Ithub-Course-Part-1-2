package Java_196_hours_main_subject.Lambda;

import java.util.List;

public class LambdaFunctions {
    public static void emploCheck(List<Employee> list_of_employs,EmployeePredicate employeePredicate){
        for (Employee employee : list_of_employs){
            if (employeePredicate.test(employee)){
                System.out.println(employee);
            }
        }
    }
}
