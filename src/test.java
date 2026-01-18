class A{
    void display()
    {
        System.out.println("class a ");
    }
}
class B extends A{
    void display(){
        System.out.println("class b ");
    }
}
class test{
    public static void main(String[] args) {
        A x=new B();
        x.display();
        A x1=new A();
        x1.display();
        B x2=new B();
        x2.display();

    }
}
