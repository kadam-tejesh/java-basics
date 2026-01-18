class X{
    public void show(){
        System.out.println("in x");
    }
}
class Y extends X{
    public void show(){
        System.out.println("in y");
    }
}
public class dynamic_method_dispatch {
    public static void main(String[] args) {
        X a=new X();
        a.show();
        a=new Y();
        a.show();
    }
}
