package MultithreadingAndConcurrencyforLLD;

public class DemoCLass {
    public static void main(String[] args) {
       // MyThread t1 = new MyThread();
        // MyThread t2 = new MyThread();
        // t1.start();
        // t2.start();
       // t1.run();

        ///  if we run t1.run instead of t1.start then t1.run is execute by the main thread
        ///  As t1.start doesn't implememted so t1 thread doesn't start its execution, and we directly call the t1.run so main thread will execute this function.


        MyThreadType2 runnable = new MyThreadType2();
        Thread t11 = new Thread(runnable, "a1");
        Thread t22 = new Thread(runnable, "a2");
        t11.start();
        t22.start();

    }
}
