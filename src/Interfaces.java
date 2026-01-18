interface Computers{
    void code();
}
class Laptop implements Computers{
    public void code(){
        System.out.println("work with laptop");
    }
}
class desktop implements Computers{
    public void code(){
        System.out.println("work with desktop");
    }
}
class developer{
    public void code(Computers lap){
        lap.code();
    }
}
public class Interfaces {
    public static void main(String[] args) {
        Computers x=new Laptop();
        Computers y=new desktop();
        developer a=new developer();
        a.code(x);
        a.code(y);

    }
}
