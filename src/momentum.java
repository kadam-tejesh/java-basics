import java.util.*;
class sll {
    static class Node {
        int mass, velocity;
        Node next;

        Node(int mass, int velocity) {
            this.mass = mass;
            this.velocity = velocity;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;
    Scanner s = new Scanner(System.in);
    int n = s.nextInt();

    public void insertion(int mass, int velocity) {
        if(n > 0) {
            Node newnode = new Node(mass, velocity);
            if (head == null) {
                head = newnode;
                tail = newnode;
            } else {
                tail.next = newnode;
                tail = newnode;
            }
            n--;
        }
    }
    public void traversal(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.mass+","+temp.velocity+" ");
            temp=temp.next;
        }
    }
    public void momentum(){
        Node temp=head;
        int sum=0;
        while(temp!=null){
            sum+=temp.mass*temp.velocity;
            temp=temp.next;
        }
        System.out.println(sum);
    }
}
public class momentum {
    public static void main(String[] args) {
        sll x=new sll();
        x.insertion(1,3);
        x.insertion(2,4);
        x.insertion(2,3);
        x.insertion(4,5);
        x.traversal();
        x.momentum();
    }
}
