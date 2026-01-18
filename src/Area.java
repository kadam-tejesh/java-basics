import java.util.*;
public class Area {

    public static void main(String args[])
    {
        int n=1900;
        boolean b=false;
        System.out.println("message");
        if(n % 4== 0)
        {
            b=true;
            if(n % 100==0)
            {
                b=false;

                if(n%400==0)
                {
                    b=true;
                }
            }
        }
        if(b==true)
        {
            System.out.println("leap year");
        }
        else
        {
            System.out.println("not year");
        }
    }
}
