import java.util.*;
class Studentss implements Comparable<Studentss>{
    int rollno;
    String name;
    public Studentss(int rollno,String name){
        this.rollno=rollno;
        this.name=name;
    }
    public String getName(){
        return name+" ->"+rollno;
    }



    public int compareTo(Studentss that) {
        if(this.rollno > that.rollno){
            return 1;
        }
        else{
            return -1;
        }
    }
}
public class ComparableComparators{

    public static void main(String[] args) {

//        Comparator<String> x=(s1,s2)-> {
//                if(s1.length()>s2.length()){
//                    return 1;
//                }
//                else{
//                    return -1;
//                }
//            };

//            public int compare(Integer i, Integer j){
//                if(i%10 > j%10){
//                    return 1;
//                }
//                else{
//                    return -1;
//                }
//            }

//        List<String> l=new ArrayList<>();
//        l.add("tejesh");
//        l.add("mokshitha");
//        l.add("tej");
//        Collections.sort(l,x);
//        System.out.println(l);

        List<Studentss> l=new ArrayList<>();
        l.add(new Studentss(98,"tejesh"));
        l.add(new Studentss(76,"mokshitha"));
        for(Studentss s:l){
            System.out.println(s.getName());
        }
        Collections.sort(l);
        for(Studentss s:l){
            System.out.println(s.getName());
        }

    }
}
