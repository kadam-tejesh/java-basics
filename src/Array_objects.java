class Students{
    int rollno;
    String name;
}
public class Array_objects {
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.rollno = 98;
        s1.name="Tejesh";
        Students s2=new Students();
        s2.rollno=97;
        s2.name="tej";
        Students s[]=new Students[2];
        s[0]=s1;
        s[1]=s2;
        for(int i=0;i<s.length;i++){
            System.out.println("student name:"+s[i].name +" roll no:"+s[i].rollno);
        }
    }


}
