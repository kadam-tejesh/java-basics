class parent{
    parent(){
        System.out.println("non parameter");
    }
    parent(int x){
        System.out.println("parameter");
    }
}
class child extends parent{
    child(){
        System.out.println("non parameter");
    }
    child(int y)
    {
        System.out.println("parameter");
    }
    child(int x,int y){
        super(x);
        System.out.println("2 parameter");
    }
}
public class parameterconst {
    public static void main(String[] args) {
        child c=new child(20,10);
        child c2=new child(10);
        child c3=new child();
    }
}
