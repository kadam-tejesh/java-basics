public class prime {
    static boolean prim(int n)
    {
        if(n<=1)
        {
            return false;
        }
        else {
            for (int i = 2; i < n; i++) {
                if(n%i==0){
                    return false;

                }

            }
            return true;
        }

    }
    public static void set(int n){
        String s=Integer.toBinaryString(n);
        String s1="";
        String res="";
        int x=0;
        for(int i=0;i<s.length();i++) {
            res+='1';
        }
            while(!s1.equals(res)){
                 x=n;
                s1=Integer.toBinaryString(x);
                n++;
        }
            System.out.println(x);

    }

    public static void main(String[] args) {
        int n=13;
        System.out.println(prim(n));
        set(n);

    }
}
