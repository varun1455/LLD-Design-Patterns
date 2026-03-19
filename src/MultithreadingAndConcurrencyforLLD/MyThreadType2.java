package MultithreadingAndConcurrencyforLLD;

public class MyThreadType2 implements Runnable{
    @Override
    public void run() {
        for(int i=1; i<6; i++){
            System.out.println("value of i " + i + " " + Thread.currentThread().getName());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
