import java.util.Collections;
import java.util.Arrays;
public class methodoverloading {
//    int area(int l, int b) {
//        return l * b;
//    }
//
//    double area(int r) {
//        return 3.14 * r * r;
//    }
//
//    float area(int x, int y, int z) {
//        return x * y * z;
//    }
//
//    public static void main(String[] args) {
//        methodoverloading x = new methodoverloading();
//        System.out.println(x.area(2, 3));
//        System.out.println(x.area(4));
//        System.out.println(x.area(1, 2, 3));
//
//
//    }
    static int rev(int n) {

        String s = Integer.toString(n);
        StringBuilder x = new StringBuilder(s);
        x.reverse();
        String rev = x.toString();
        int n1=Integer.parseInt(rev);
        return n1;

    }
    static void rev(String a[]){

        Collections.reverse(Arrays.asList(a));
        System.out.println("reversed array:"+Arrays.asList(a));
    }
    public static void main(String args[])
    {
        System.out.println(rev(123));
        String a[]={"1","2","3"};
        rev(a);
    }
}
