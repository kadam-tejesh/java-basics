 class Cylinder{
 public int radius,height;
  double Circumference(){
     return 2 * 3.14 * radius;
 }
 double volume(){
     return 3.14 * radius * radius * height;
 }

}
public class Classandobjects {
    public static void main(String[] args) {
        Cylinder c= new Cylinder();
        c.radius=2;
        c.height=4;
        System.out.println(c.Circumference());
        System.out.println(c.volume());
    }
}
