interface a{
    void meth();
    void meth1();
}
class c implements a{
   public void meth(){
       System.out.println("a");
   }
   public void meth1(){
       System.out.println("b");
   }
}


public class testInterface {
    public static void main(String[] args) {
        c x= new c();
        x.meth();
        x.meth1();
    }
}
