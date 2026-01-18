import java.util.Arrays;

public class rotation{
    public static void main(String[] args) {
       int a[]={1,2,3,4,5};

//       for(int k=0;k<3;k++) {
//           int temp = a[0];
//           for (int i = 1; i < a.length; i++) {
//               a[i - 1] = a[i];
//           }
//
//           a[a.length - 1] = temp;
//       }
//       for(int x: a)
//       {
//           System.out.print(x+" ");
//       }
       int index=2,key=10;
      for(int i=a.length-1;i>2;i--)
       {
           a[i]=a[i-1];
       }
       a[index]=key;
       System.out.println(Arrays.toString(a));



    }
}