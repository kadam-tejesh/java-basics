public class digtis {
    public static void main(String[] args) {
        int n=257;
        int a;
        int count =0;
        // seperating the digits
        while(n!=0)
        {
            a=n%10;
            System.out.println(a);
            count++;
            n= n/10;
        }
        // count no of digits
        System.out.println(count);
        // reverse a given input
        int x=25652;
        String s= Integer.toString(x);
        System.out.println(s);
        String r="";
        char ch;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            r=ch+r;
        }
        int b=Integer.parseInt(r);
        System.out.println(b);
        // palindrone or not
        if (s.equals(r)){
            System.out.println("pall");
        }
        else{
            System.out.println("not pall");
        }
        // amstrong of a number
        int y=153;
        int z;
        int p=y;
        int l= String.valueOf(y).length();
        int sum=0;
        while(y>0)
        {
            z=y%10;
            sum+=(int)Math.pow(z,l);
            y=y/10;
        }
        if(p==sum)
        {
            System.out.println("amstrong");
        }
        else {
            System.out.println("not a amstrong");
        }
    }
}
