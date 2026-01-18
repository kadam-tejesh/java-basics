public class synchronization {
    public static void main(String args[]) throws Exception{
        brick x=new brick();
        Runnable r1=()->{
            for(int i=0;i<500;i+=50){
                x.run();
            }
        };
        Runnable r2=()->{
            for(int i=0;i<1000;i+=50){
                x.run();
            }
        };
        Runnable r3=()->{
            for(int i=0;i<1000;i+=50){
                x.run();
            }
        };
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);
        Thread t3=new Thread(r3);
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println(x.brick_count);

    }
}
class brick{
    int brick_count=0;
    public  synchronized void run(){
        brick_count+=50;
    }
}
