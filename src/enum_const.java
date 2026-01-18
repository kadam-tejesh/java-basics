enum Status{
    Running,failed,pickup,success;
}
enum laptops{
    dell(100),apple,hp(200);
    private int price;
    private laptops(){
       price=300;
    }
    private laptops(int price){
        this.price=price;
    }
    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        this.price=price;
    }
}
public class enum_const {
    public static void main(String[] args) {
//        Status s=Status.failed;
//        System.out.println(s);
//        Status[] ss=Status.values();
//        for(Status i:ss){
//            System.out.println(i+"->"+i.ordinal());
    //}
        for(laptops l:laptops.values()){
            System.out.println(l+"->"+l.getPrice());
        }
        laptops l=laptops.dell;
        l.setPrice(400);
        System.out.println(l+"->"+l.getPrice());

    }
}
