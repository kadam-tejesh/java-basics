import java.util.*;
public class delottie_questions {
    public static void count(int n,int k){
        int final_count=0;
        for(int i=0;i<n;i++){
            String s=Integer.toBinaryString(i);
            int count=0;
            for(char c:s.toCharArray()){
                if(c=='1'){
                    count++;
                }
            }
            if(count==2){
                final_count++;
            }
        }
        System.out.println(final_count);
    }
    public static void pushing_zeroes(int[] a){
        int count=0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
                a[count++]=a[i];
            }
        }
        for(int i=count;i<a.length;i++){
            a[i]=0;
        }
        System.out.println(Arrays.toString(a));
    }
    public static void virus(int[] a,int v){
        int index=0;
        for(int i:a){
            a[index++]=i >> v;
        }
        System.out.println(Arrays.toString(a));
    }
    public static void mains(int[] a){
        int count=0;
        int prev=a[0];
       for(int i:a){
           if(i<prev){
               count++;
           }
           prev=i;
       }
        System.out.println(count);
    }
    public static void repeat(String s){
        char prev=s.charAt(0);
        int count=1;
        String x="";
        for(int i=1;i<s.length();i++){
            char c=s.charAt(i);
            if(c==prev){

                count++;

            }
            if(c!=prev){
                x+=prev+String.valueOf(count);
                count=1;
            }
            prev=c;
        }
        x+=prev+String.valueOf(count);
        System.out.println(x);
    }
    public static void freq(int[] a){
        int max_count=0;

        for(int i=0;i<a.length;i++){
            int count=0;
            for(int j=0;j<a.length;j++){
                if(a[i]==a[j]){
                    count++;
                }
            }
            max_count=Math.max(count,max_count);
        }
        System.out.println(max_count);
    }
    public static void check_sum(int[] a){
       int total_sum=0;
        int index=0;
        for(int i=0;i<a.length;i++){
            String s=Integer.toString(a[i]);
            char min='9',max='0';
            for(char c:s.toCharArray()){

                if(c<min){
                    min=c;
                }
                if(c>max){
                    max=c;
                }
            }
            s=s.replace(String.valueOf(min),"");
            s=s.replace(String.valueOf(max),"");
            int y=Integer.parseInt(s);
            int sum=digits(y);
            System.out.println(sum);
            total_sum+=sum;

        }
        System.out.println(total_sum);


    }
    public static int digits(int y)
    {
        int sum=0;
        while(y>0){
            int a=y%10;
            sum+=a;
            y=y/10;
        }
        return sum;
    }

    public static void main(String[] args) {
//        count(7,2);
//        int a[]={4,0,1,3,0,5,0,9};
//        pushing_zeroes(a);
//        int n[]={1,2,3,4,5};
//        virus(n,2);
//        int b[]={4,3,7,2,6,1};
//        mains(b);
//        repeat("aaabbc");
//        freq(a);
        int[] a={1223,234,3445,456};
        check_sum(a);
    }
}
