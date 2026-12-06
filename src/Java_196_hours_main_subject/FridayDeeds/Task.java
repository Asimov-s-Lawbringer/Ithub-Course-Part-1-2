package Java_196_hours_main_subject.FridayDeeds;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task {
    public static void getAge(){
        Scanner input = new Scanner(System.in);
        try {
            int age = input.nextInt();
            if ( age < 0) {
                throw new IllegalArgumentException("Вам "+ age + " Вы ещё не существуете");
            }
        }
        catch(InputMismatchException err){
            System.out.println("У вас тут : "+ err);
        }
        finally {
            System.out.println("Так или иначе вы Анчоус");
            input.close();
        }
    }

}
