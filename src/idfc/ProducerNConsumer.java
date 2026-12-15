package idfc;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;

public class ProducerNConsumer {
    public static void main(String[] args) {
        ArrayBlockingQueue<Integer> q=new  ArrayBlockingQueue<>(5);
        Thread producer=new Thread(
                ()-> {
                    try {
                      for(int i=0;i<=10;i++){
                          q.add(i);
                          System.out.println("produced :"+i);
                          Thread.sleep(200);
                      }
                    } catch (Exception e) {

                    }
                }
        );
        Thread consumer =new Thread(
                ()-> {
                    try {
                        for(int i=0;i<=10;i++){
                            int item=q.take();
                            System.out.println("consumed :"+item);
                            Thread.sleep(500);
                        }
                    } catch (Exception e) {

                    }
                }
        );
        producer.start();
        consumer.start();

    }
}
