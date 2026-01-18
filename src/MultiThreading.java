public class MultiThreading {
    public static void main(String[] args) throws InterruptedException {
//        Thread t1=new Thread();
//        t1.start();
//        employee t2=new employee("employee");
//        t2.start();
//        manager m1=new manager();
//        Thread t3=new Thread(m1,"manager");
//        t3.start();
//        System.out.println(Thread.activeCount());
        Runnable r1=()->{
            for(int i=0;i<10;i++){
            //System.out.println("tejesh");
            }};

        Runnable r2=()-> {
            for (int j = 0; j <10; j++) {
                //System.out.println("Mokshi");
            }
        };
        Thread t1=new Thread(r1,"employee");
        Thread t2=new Thread(r2,"mananger");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        t1.sleep(1000);
        t2.start();
        System.out.println(t1.getState());
    }
}
class employee extends Thread{
    employee(String name){
        super(name);
    }
    @Override
    public void run(){
        System.out.println("tejesh:"+Thread.currentThread().getName());
    }
}
class manager implements Runnable{
    @Override
    public void run(){
        System.out.println("Mokshi:"+Thread.currentThread().getName());
    }
}