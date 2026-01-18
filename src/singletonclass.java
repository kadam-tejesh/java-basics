import java.util.Date;
class student{
    private String rollno;
    private static int count=1;
    private static String setrollno(){
        Date d= new Date();
        String s= "svce" +(d.getYear()+ 1900) +" "+ count;

        count ++;
        return s;

    }
    student(){
        rollno=setrollno();
    }
     public void p(){
        System.out.println(rollno);
     }

}
public class singletonclass {
    public static void main(String[] args) {
        student x= new student();
        student y = new student();
        x.p();
        y.p();

    }
}
