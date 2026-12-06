//import Game.PlayersProps;
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//        PlayersProps player1 = new PlayersProps();
//        player1.name = "Buba";
//        player1.level = 4;
//        player1.score = 63;
//        player1.lives = 3;
//        player1.isVip = false;
//
//        PlayersProps player2 = new PlayersProps();
//        player2.name = "Pudge";
//        player2.level = 17;
//        player2.score = 57;
//        player2.lives = 3;
//        player2.isVip = true;
//
////        if (player1.isTenLevel()){
////            System.out.println("Вы достигли 10 уровня!");
////        }
////        else {
////            System.out.println("Вы не достигли 10 уровня!");
////        }
//
////        System.out.println(whoIsMassive(player1,player2));
//
////        Scanner scanner = new Scanner(System.in);
////        int input = scanner.nextInt();
////        switch (input){
////            case 1:
////                System.out.println("Вы выбрали Пиццу,с Вас 500р");
////                break;
////            case 2:
////                System.out.println("Вы выбрали Бургер,с Вас 350р");
////                break;
////            case 3:
////                System.out.println("Вы выбрали Суши,с Вас 700р");
////                break;
////            case 4:
////                System.out.println("Вы выбрали Бургер,с Вас 450р");
////                break;
////            case 5:
////                System.out.println("Вы выбрали Десерт,с Вас 250р");
////                break;
////            default:
////                System.out.println("Перехочеш");
////
////        }
//
//        //Одномерный массив
//        int[] numbers;
//        numbers = new int[10];
//        //Двумерный массив
//        int[][] twoD = new int[5][5];
//
//        //Оценки
//        int[] grades = {5,4,3,5,2,4,7,3};
//
//        //Вывод оценок
//        System.out.println("Список оценок:");
//        for(int i = 0; i < grades.length; i++) {
//            System.out.println(grades[i]);
//        }
//
//        //Вычисление среднего
//        int battery = 0;
//        for (int grade : grades) {
//            battery = grade + battery;
//        }
//        float Avg = (float) battery / grades.length;
//        System.out.println("Средняя оценка:" + " " + Avg);
//
//        //Вычисление Максимума
//        int max = 0;
//        for (int i = 0; i < grades.length - 1; i++){
//            if (grades[i] > grades[i + 1]){
//                    max = grades[i];
//            }
//        }
//        System.out.println("Максимальная оценка:" + " " + max);
//
//        //Количество студентов с оценкой "5"
//        int count_of_student = 0;
//        for(int grade: grades){
//            if (grade == 5){
//                count_of_student++;
//            }
//        }
//
//
//        System.out.println("Количество студентов с оценкой 5:" + " " + count_of_student);
//
//        //Количество студентов с оценкой меньше трех
//        int count_of_amateurs = 0;
//        for(int grade: grades){
//            if (grade < 3){
//                count_of_amateurs++;
//            }
//        }
//
//
//        //System.out.println("Количество студентов с оценкой меньше трех:" + " " + count_of_student);
//
//        //Помним про break/continue в циклах!
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Калькулятор TM");
//
//        System.out.print("Введите первое число: ");
//        double first = scanner.nextDouble();
//
//        System.out.print("Введите знак операции + - * / : ");
//        char operation = scanner.next().charAt(0);
//
//        System.out.print("Введите второе число: ");
//        double second = scanner.nextDouble();
//        Double result = Calc.calculate(first, operation, second);
//
//        if (result != null) {
//            System.out.println("Результат: " + result);
//        }
//
//        scanner.close();
//
//    }
//
//
//}
