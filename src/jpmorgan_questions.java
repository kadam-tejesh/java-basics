import java.util.*;
public class jpmorgan_questions {
    public static void display(int[] a){
        Stack<Integer> s=new Stack<>();
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=a.length-1;i>=0;i--){
            int num=a[i];
            while(!s.isEmpty() && s.peek()>=num){
                s.pop();
            }
            m.put(num,s.isEmpty()?-1:s.peek());
            s.push(num);
        }
        int[] res=new int[a.length];
        for(int i=0;i<a.length;i++){
            res[i]=m.get(a[i]);
        }
        System.out.println(Arrays.toString(res));
    }
    public static void sort(Stack<Integer> s){
       int top=s.pop();
       Integer[] a=new Integer[s.size()];
       int index=0;
       for(int i:s){
           a[index++]=i;
       }
        while(!s.isEmpty()){
            s.pop();
        }

       Arrays.sort(a,Collections.reverseOrder());
        System.out.println(Arrays.toString(a));
        s.push(top);
        for(int i=0;i<a.length;i++){
            s.push(a[i]);
        }
//        System.out.println(s);

        System.out.println(s);
    }

    public static void main(String[] args) {
        int[] a={4, 8, 5, 2, 25};
        display(a);
        Stack<Integer> s=new Stack<>();
        s.push(2);
        s.push(3);
        s.push(1);
        s.push(4);
        sort(s);
    }
}
