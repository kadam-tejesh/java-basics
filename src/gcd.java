import java.util.Arrays;
public class gcd {
    static void g(int x, int y)
    {
        int temp;
        if(y>x)
        {
            temp=x;
            x=y;
            y=temp;
        }
        for(int i=x;i>0;i--)
        {
            if(x%i == 0 && y%i==0)
            {
                System.out.println(i);
                break;
            }
        }
    }
    static void s(int a[])
    {
      Arrays.sort(a);
      int l=a[a.length-1];
      System.out.println(l);
    }

    public static void main(String args[]) {
        g(20,28);
        int a[]={1,4,3,2,5};
        s(a);


        }
}

