class Animal implements Runnable{
    public void run(){
        for(int i=1;i<=5;i++){
        System.out.println("Animal");
        try{
            Thread.sleep(20);
        }
        catch(Exception e){
            e.getStackTrace();
        }
        }
    }
}
class Fishes implements Runnable{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Fishes");
            try{
                Thread.sleep(20);
            }
            catch(InterruptedException e){
                e.getStackTrace();
            }
        }
    }
}
public class Threads {
    public static void main(String[] args) {
        Runnable r1=new Animal();
        Runnable r2=new Fishes();
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);

            t1.start();

            t2.start();


    }
}
