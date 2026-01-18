import java.util.*;
import java.lang.*;
public class Quadratic {
    public static void main(String args[])
    {
        int a,b,c;
        double r1,r2;
        System.out.println("enter the a b c values");
        Scanner s=new Scanner(System.in);
        a=s.nextInt();
        b=s.nextInt();
        c=s.nextInt();
        r1=-b+Math.sqrt((b*b-(4*a*c)))/(2*a);
        r2=-b-Math.sqrt((b*b-(4*a*c)))/(2*a);
        System.out.println("the roots are:"+r1);
        System.out.println(r2);


    }
}
