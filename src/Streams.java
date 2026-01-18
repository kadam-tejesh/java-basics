import java.util.stream.Stream;
import java.util.*;

import static java.util.Locale.filter;

public class Streams {
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,2,5,4,3);
        int result = l.stream().filter(n->n%2==0).map(n->n*2).reduce(0,(a,b)->a+b);
//        x.forEach(n->System.out.println(n));
        System.out.println(result);
    }
}
