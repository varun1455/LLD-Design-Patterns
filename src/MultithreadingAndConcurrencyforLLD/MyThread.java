package MultithreadingAndConcurrencyforLLD;

class MyThread extends Thread {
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

    public void m1(){
        System.out.println("MyThread1");
    }
}
