public class string {
    public static void main(String[] args) {
        String s="Welcome";
        System.out.println("length:"+s.length());
        System.out.println("upper case:"+s.toUpperCase());
        System.out.println("lower case:"+s.toLowerCase());
        System.out.println("substring:"+s.substring(2));
        System.out.println("substring:"+s.substring(2,4));
        String s1="hello";
        String s2= new String("hello");
        String s3="hello";
        System.out.println("equals to:"+s1.equals(s2));
        System.out.println("compares with:"+s1.compareTo(s3));
        System.out.println("char at:"+s.charAt(2));
        System.out.println("index of:"+s.indexOf("l"));
    }
}
