class Race implements Runnable{
    int count=0;
    //if not synchronized exact count value is maintained
//    public void run(){
//        count++;
//    }
    //if synchronized keyword is used upto some extent the mutation is maintained
    public synchronized void run(){
        count++;
    }
}
public class Race_condition {
    public static void main(String[] args) {
        Race r1=new Race();
        // lambda expressions in threads
        Runnable r=()->{
          for(int i=1;i<=10000;i++){
              r1.run();
          }
        };
        Runnable r2=()->{
            for(int i=1;i<=10000;i++){
                r1.run();
            }
        };
        Thread t1=new Thread(r);
        Thread t2=new Thread(r2);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }
        catch(InterruptedException e){
            e.getStackTrace();
        }
        System.out.println(r1.count);
    }
}
