package Java_196_hours_main_subject.Threads;

public class SubThreadSecond implements Runnable{
    @Override
    public void run(){
        for (char current_character = 'A';current_character < 'J';current_character++){
            System.out.println(current_character);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
