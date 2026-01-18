import java.util.*;
public class array {
    public static void array(int n){
        List<Integer> l=new ArrayList<>();
        int n_sum=(n*(n+1))/2;
        System.out.println("sum:"+n_sum);
    }
    public static void main(String[] args) {
        array(4);
        int a[]={2,3,1,7,4};
        Arrays.sort(a);
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
            sum+=a[i];
        }
        System.out.println("sum:"+sum);
        int l=a.length;

        System.out.println("max element:"+a[l-1]);
        System.out.println("second max element:"+a[l-2]);
        int key=3,pos=0,flag=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==key)
            {
                flag=1;
                pos=i+1;
                break;
            }
        }
        if(flag==1)
        {
            System.out.println("position:"+pos);

        }
        else {
            System.out.println("not found");
        }

    }
}
