// Nested classes
//class Super{
//    int  x= 10;
//    class sub{
//        int y=20;
//        void display(){
//            System.out.println(x);
//            System.out.println(y);
//        }
//    }
//}
//public class innerclasses {
//    public static void main(String[] args) {
//        Super s1= new Super();
//        Super.sub s2=s1.new sub();
//        s2.display();
//    }
//}

// local inner classes
//class A1{
//    int x=10;
//    void display(){
//        class B{
//            int y=20;
//            void display1(){
//                System.out.println(x+" "+y);
//            }
//        }
//        B y= new B();
//        y.display1();
//    }
//}
//public class innerclasses{
//    public static void main(String[] args) {
//
//
//        A1 x = new A1();
//        x.display();
//
//    }
//}
// anonymous classes
//abstract class A2{
//
//    abstract void meth1();
//}
//public class innerclasses{
//    public static void main(String[] args) {
//        A2 x=new A2(){
//            public void meth1()
//            {
//                System.out.println("anonymous classes");
//            }
//        };
//        x.meth1();
//
//    }
//}
// static nested inner classes
class demo{
    static int x=10;
    static class demo1{
        int y=20;
        void display(){
            System.out.println(x+" "+y);
        }
    }
}
public class innerclasses{
    public static void main(String[] args) {
        demo.demo1 x=new demo.demo1();
        x.display();
    }
}
