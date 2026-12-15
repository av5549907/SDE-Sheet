package locks;

public class MainLock {
    public static void main(String[] args) throws InterruptedException {
        LockCounter lockCounter=new LockCounter();
        Runnable task=()->{
            for (int i=0;i<100;i++){
               lockCounter.increment();
            }
        };

        Thread t1=new Thread(task);
        Thread t2=new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Count : "+lockCounter.getCount());

    }
}
