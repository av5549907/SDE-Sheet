package multithreadings;

public class PrintOddNEven {

    private int limit=10;
    private volatile int counter=1;
    public void printOdd(){
        synchronized (this){
            while(counter<limit){
                try{
                    while (counter%2==0){
                        wait();
                    }
                }catch (InterruptedException e){
                    System.out.println(Thread.currentThread().getName()+" : "+counter);
                }
                counter++;
                notify();
            }

        }
    }

    public void printEven(){
        synchronized (this){
            while(counter<limit){
                try{
                    while (counter%2==0){
                        wait();
                    }
                }catch (InterruptedException e){
                    System.out.println(Thread.currentThread().getName()+" : "+counter);
                }
                counter++;
                notify();
            }

        }
    }

    public static void main(String[] args) {
        PrintOddNEven oe=new PrintOddNEven();
    }
}
