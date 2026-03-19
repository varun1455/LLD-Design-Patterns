package MultithreadingAndConcurrencyforLLD;


public class WaitExample {
    public synchronized void m1() {
        try {
            System.out.println(Thread.currentThread().getName() + " Thread is waiting");
            wait();
            System.out.println(Thread.currentThread().getName() + " Thread starts executing");
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + " Thread completed its execution");


    }
    public synchronized void m2(){
        System.out.println("Notifying the waiting thread");
        notifyAll();
    }
}

class Demo{
    public static void main(String[] args) {
        WaitExample example = new WaitExample();

        Thread t1 = new Thread(example::m1, "Thread 1");
        Thread t2 = new Thread(example::m1, "Thread 2");
        Thread t3 = new Thread(()-> {
            try{
                Thread.sleep(3000);
                example.m2();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Thread 3");

//        Thread t4 = new Thread(()-> {
//            try{
//                System.out.println("T4 started");
//                Thread.sleep(5000);
//                example.m2();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }, "Thread 4");


        t1.start();
        t2.start();
        t3.start();
//        t4.start();

    }

}