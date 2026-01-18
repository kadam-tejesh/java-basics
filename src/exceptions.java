//class MyException extends Exception{
//
//    public MyException(String s){
//        super(s);
//    }
//}
class exceptions{
    public static int add(int x,int y) throws ArithmeticException{
        int res=x/y;
        return res;
    }
    public static void calling() throws ArithmeticException{
        add(9,0);
    }
    public static void main(String[] args) {
        try {
            calling();
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
    }
}