

class constructor1 {
    int length,breadth;
    public  constructor1(){
        length=1;
        breadth=1;
    }
    public constructor1(int l,int b){
        length=l;
        breadth=b;
    }
    public int area() {
        return (length * breadth);
    }

}
public class constructor{
    public static void main(String[] args) {
//        constructor1 x= new constructor1(2,3);
//        constructor1 x1= new constructor1();
//        x1.area();
//        x.area();
        constructor1 c[]=new constructor1[3];
        c[0]=new constructor1(2,3);
        c[1]=new constructor1(4,6);

        for(int i=0;i<c.length-1;i++)
        {
            System.out.println(c[i].area());
        }

    }
}

