public class numtowords {
    public static void main(String[] args) {


        int n = 256;
        String x = Integer.toString(n);
        char c[]=x.toCharArray();
        for (int i = 0; i < x.length(); i++)
        {
            if(c[i]=='1')
            {
                System.out.print("one ");
            }
            else if(c[i]=='0')
            {
                System.out.println("zero");
            }
            else if(c[i]=='2')
            {
                System.out.print("Two ");
            }
            else if(c[i]=='3')
            {
                System.out.print("Three ");
            }
            else if(c[i]=='4')
            {
                System.out.print("Four ");
            }
            else if(c[i]=='5')
            {
                System.out.print("five ");
            }
            else if(c[i]=='6')
            {
                System.out.print("six ");
            }
            else if(c[i]=='7')
            {
                System.out.print("Seven ");
            }
            else if(c[i]=='8')
            {
                System.out.print("eight ");
            }
            else if(c[i]=='9')
            {
                System.out.println("nine ");
            }
            else{
                System.out.println("not a number");
            }
        }
        // fibnocci series
        int a=0;
        int b=1;
        int v=6;
        for(int i=0;i<v;i++)
        {
            System.out.print(a);
            int y=a+b;
            a=b;
            b=y;
        }
    }

}
