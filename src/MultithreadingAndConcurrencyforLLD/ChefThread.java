package MultithreadingAndConcurrencyforLLD;

public class ChefThread extends Thread{
    private final Object lock;

    public ChefThread(Object lock){
        this.lock = lock;
    }

    @Override
    public void run() {
        synchronized (lock){
            try {
                System.out.println("Preparing the food");
                Thread.sleep(5000);
                System.out.println("Food is Prepared");
                lock.notify();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
