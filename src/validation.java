public class validation {
    static boolean validate(String n)
    {
        return n.matches("[a-zA-Z\\s]*");
    }
    static boolean validate(int age)
    {
        return age>=3 && age<=20;
    }

    public static void main(String[] args) {
        System.out.println(validate("*"));
        System.out.println(validate(13));
    }
}
