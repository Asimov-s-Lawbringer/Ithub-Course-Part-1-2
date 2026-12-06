package Java_196_hours_main_subject.KT_1_Calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //System.out.println(factorial(5.0));
        Scanner scanner = new Scanner(System.in);
        Boolean factor_flag = false;
        Boolean dump_flag = false;

        List<Double> dump_results = new ArrayList<>();

        System.out.println("Добро пожаловать в долгожданный калькулятор™");
        System.out.println("Он умеет многое...");
        System.out.println(" ");
        System.out.println("Начало работы, для прекращения в любой момент нажмите \"x\""); //типа крестик

        while (true){
            System.out.println("Введите первое число:");
            String first_value = scanner.nextLine();
            if(first_value.equals("x")){
                return;
            }

            System.out.println("Введите символ операции:");
            String operator_sign = scanner.nextLine();
            if(operator_sign.equals("x")){
                return;
            }

            System.out.println("Введите второе число:");
            String second_value = scanner.nextLine();
            if(second_value.equals("x")){
                return;
            }

            System.out.println("Хотите Факториал результата вычислений?:");
            String factorial_option = scanner.nextLine();
            if(factorial_option.equals("x")){
                return;
            } else if (factorial_option.equals("y")) {
                factor_flag = true;
                System.out.println("Принято!");
            } else if (factorial_option.equals("n")){
                factor_flag = false;
                System.out.println("Принято!");
            } else {
                System.out.println("Введено что то отличное от y/n, Калькулятор принял это как \"Нет\"");
                factor_flag = false;
            }

            System.out.println("Хотите увидеть список результатов операций?:");
            String dump_option = scanner.nextLine();
            if(dump_option.equals("x")){
                return;
            } else if (dump_option.equals("y")) {
                dump_flag = true;
                System.out.println("Принято!");
            } else if (dump_option.equals("n")){
                dump_flag = false;
                System.out.println("Принято!");
            } else {
                System.out.println("Введено что то отличное от y/n, Калькулятор принял это как \"Нет\"");
                dump_flag = false;
            }


            switch (operator_sign){
                case "+":
                    System.out.println("Основное вычисление:");
                    Double addition_result = Double.valueOf(first_value) + Double.valueOf(second_value);
                    System.out.println(first_value + operator_sign + second_value + "=" + addition_result);
                    System.out.println("Вычисление завершено.");
                    if (factor_flag){
                        System.out.println("Значение факториала:");
                        System.out.println(factorial(addition_result));
                    }
                    if (dump_flag){
                        System.out.println("Вывод журнала результатов операций:");
                        if (dump_results.size() == 0){
                            System.out.println("Журнал пуст");
                        }
                        for (Double curr_D : dump_results){
                            System.out.println(curr_D);
                        }
                    }
                    System.out.println("======================================================================");
                    System.out.println(" ");
                    dump_results.add(addition_result);
                    break;
                case "-":
                    System.out.println("Основное вычисление:");
                    Double deduction_result = Double.valueOf(first_value) - Double.valueOf(second_value);
                    System.out.println(first_value + operator_sign + second_value + "=" + deduction_result);
                    System.out.println("Вычисление завершено.");
                    if (factor_flag){
                        System.out.println("Значение факториала:");
                        System.out.println(factorial(deduction_result));
                    }
                    if (dump_flag){
                        System.out.println("Вывод журнала результатов операций:");
                        if (dump_results.size() == 0){
                            System.out.println("Журнал пуст");
                        }
                        for (Double curr_D : dump_results){
                            System.out.println(curr_D);
                        }
                    }
                    System.out.println("======================================================================");
                    System.out.println(" ");
                    dump_results.add(deduction_result);
                    break;
                case "*":
                    System.out.println("Основное вычисление:");
                    Double multiply_result = Double.valueOf(first_value) * Double.valueOf(second_value);
                    System.out.println(first_value + operator_sign + second_value + "=" + multiply_result);
                    System.out.println("Вычисление завершено.");
                    if (factor_flag){
                        System.out.println("Значение факториала:");
                        System.out.println(factorial(multiply_result));
                    }
                    if (dump_flag){
                        System.out.println("Вывод журнала результатов операций:");
                        if (dump_results.size() == 0){
                            System.out.println("Журнал пуст");
                        }
                        for (Double curr_D : dump_results){
                            System.out.println(curr_D);
                        }
                    }
                    System.out.println("======================================================================");
                    System.out.println(" ");
                    dump_results.add(multiply_result);
                    break;
                case "/":
                    System.out.println("Основное вычисление:");
                    if (second_value.equals("0")){
                        //throw new ArithmeticException("Не стоит делить на ноль,иначе..");
                        System.out.println("Вы попытались поделить число на ноль, Завершение Работы...");
                        return;
                    }
                    Double division_result = Double.valueOf(first_value) / Double.valueOf(second_value);
                    System.out.println(first_value + operator_sign + second_value + "=" + division_result);
                    System.out.println("Вычисление завершено.");
                    if (factor_flag){
                        System.out.println("Значение факториала:");
                        System.out.println(factorial(division_result));
                    }
                    if (dump_flag){
                        System.out.println("Вывод журнала результатов операций:");
                        if (dump_results.size() == 0){
                            System.out.println("Журнал пуст");
                        }
                        for (Double curr_D : dump_results){
                            System.out.println(curr_D);
                        }
                    }
                    System.out.println("======================================================================");
                    System.out.println(" ");
                    dump_results.add(division_result);
                    break;
                default:
                    System.out.println("Калькулятор не понял что вы от него хотели, попробуйте ещё раз");
            }
        }
    }

        public static Double factorial(Double target){
            if (target <= 1){
                return 1.0;
            }
            return target * factorial(target-1);
        }
}
