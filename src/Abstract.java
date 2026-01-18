abstract class shape{
    abstract void per();
    abstract void area();
}
class rec extends shape{
    int l,b;
    rec(){
        l=2;
        b=3;
    }
    void per()
    {
        System.out.println(2*(l+b));
    }
    void area()
    {
        System.out.println(l*b);
    }
}
class circle extends shape{
      int r;
      circle(){
          r=4;
      }
    void per()
    {
        System.out.println(2 * 3.14 * r);
    }
    void area()
    {
        System.out.println(3.14 * r * r);
    }

}

public class Abstract {
    public static void main(String[] args) {


        shape x = new circle();
        shape y= new rec();
        x.per();
        x.area();
        y.per();
        y.area();
    }

}
