package MultithreadingAndConcurrencyforLLD;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class MyCallable implements Callable<Integer> {

//    AtomicInteger count = new AtomicInteger();
    Integer count = 0;
    @Override
    public Integer call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " is updating count value");
        synchronized (this){
            for(int i=0; i<60000; i++){
//                count.incrementAndGet();
                count++;
            }
        }

//        System.out.println(count + " Final value from thread " + Thread.currentThread().getName());
        return count;
    }
}
