package Java_196_hours_main_subject.Threads;

public class SubThreadFirst implements Runnable{
    @Override
    public void run(){
        for (int i = 0; i<11; i++){
            System.out.println(i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
