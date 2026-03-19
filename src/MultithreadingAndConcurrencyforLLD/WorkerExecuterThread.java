package MultithreadingAndConcurrencyforLLD;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WorkerExecuterThread implements Runnable{
    private int taskId;
    public WorkerExecuterThread(int id){
        this.taskId = id;
    }
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing " + taskId);
        //            Thread.sleep(100);

//            synchronized (this){
//                System.out.println(Thread.currentThread().getName() + " is in now waiting state " + taskId);
//                this.wait(50);
//            }
        System.out.println(Thread.currentThread().getName() + " finished task: " + taskId);
    }
}

class ExecuteDemo{

    public static void main(String[] args) {

        ExecutorService fixedPool = Executors.newFixedThreadPool(3);
        ExecutorService cachedPool = Executors.newCachedThreadPool();

        for(int i=1; i<=1000000; i++){
            cachedPool.submit(new WorkerExecuterThread(i));
//            fixedPool.submit(new WorkerExecuterThread(i));
        }

        cachedPool.shutdown();
//        fixedPool.shutdown();
    }
}
