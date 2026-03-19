package MultithreadingAndConcurrencyforLLD;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DemoCallable {
    public static void main(String[] args) {
        int threadCount = 3;
        ExecutorService threadPool = Executors.newFixedThreadPool(threadCount);
        List<Future<Integer>> futures = new ArrayList<>();
//        Callable<AtomicInteger> t1 = new MyCallable();
        for(int i=0; i<threadCount; i++){
            futures.add(threadPool.submit(new MyCallable()));
        }

        try{

            for(Future<Integer> f : futures){
                System.out.println(f.get());
            }
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
//        System.out.println("Final value = " + count.get());

//            Future<Integer> f1 =
//            Future<Integer> f2 = threadPool.submit(thread1);
//            Future<Integer> f3 = threadPool.submit(thread1);
//            System.out.println("From future 1 " + f1.get());
//            System.out.println("From future 2 " + f2.get());
//            System.out.println("From future 3 " + f3.get());

//        } catch (ExecutionException | InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        threadPool.shutdown();
    }
}
