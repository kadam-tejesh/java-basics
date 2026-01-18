class test1{
    private int x;
    public void setInt(int x){
        this.x=x;
    }
    public int getInt(){
        return x;
    }
}
public class statics {
    public static void main(String[] args) {
        test1 a=new test1();
        a.setInt(10);
        System.out.println(a.getInt());
    }
}
