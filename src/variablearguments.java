import java.util.Arrays;
public class variablearguments {
    static void discount(int ...x)
    {
        Arrays.sort(x);
        System.out.println(x[x.length-1]);
        int sum=0;
        for(int i=0;i<x.length;i++)
        {
            sum+=x[i];
        }
        System.out.println("sum "+sum);
        if(sum<500){
            System.out.println("10%");
        }
        else if(sum>500 && sum <1000){
            System.out.println("20%");
        }
        else{
            System.out.println("30%");
        }
    }

    public static void main(String[] args) {
        discount(500,200,300,400,100);
    }
}
