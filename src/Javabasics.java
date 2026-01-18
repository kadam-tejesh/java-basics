import java.lang.*;
public class Javabasics {
    public static void main(String[] args) {
        String s="tejesh@gmail.com";
        if(s.endsWith("@gmail.com"))
            System.out.println("email");
        int l=s.lastIndexOf("@");
        System.out.println("user name:"+s.substring(0,l));
        System.out.println("domain name:"+s.substring(l+1));

    }
}
