package Java_196_hours_main_subject.Threads;

public class Main {
    public static void main(String[] args) {
        SubThreadFirst subThreadFirst = new SubThreadFirst();
        SubThreadSecond subThreadSecond = new SubThreadSecond();

        Thread f = new Thread(subThreadFirst);
        f.start();
        Thread s = new Thread(subThreadSecond);
        s.start();

        while(true){
            for (int j=0;j < 101;j++){
                int k = j - 1;
            }
            if (!f.isAlive() && !s.isAlive()){
                System.out.println("Завершение работы...");
                break;
            }
        }
    }
}
