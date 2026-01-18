@FunctionalInterface
interface car{
    int add(int x,int y);
        }
class lambda_expressions{
    public static void main(String[] args) {
        car x=(a,b)->a+b;
        System.out.println(x.add(2,3));
    }

}

