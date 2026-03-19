package MultithreadingAndConcurrencyforLLD;

public class WaiterThread extends Thread{

    private final Object lock;


    public WaiterThread(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run(){
        synchronized (lock){
            System.out.println("Waiting for the food to be ready");
            try {
                lock.wait();
                System.out.println("Food is now ready");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
