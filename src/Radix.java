// Java program to illustrate the
// radix() method of Scanner class in Java

import java.util.*;

public class Radix {
    public static void main(String[] argv)
            throws Exception
    {

        String s = "Geeksforgeeks";

        // create a new scanner
        // with the specified String Object
        Scanner scanner = new Scanner(s);

        // print a line of the scanner
        System.out.println("Scanner String: "
                + scanner.nextLine());

        // print the default radix
        System.out.println("Default Radix value: "
                + scanner.radix());

        // change the radix of this scanner
        scanner.useRadix(30);

        System.out.println("Radix changed to 30");

        // print the default radix
        System.out.println("Default Radix value: "
                + scanner.radix());

        // close the scanner
        scanner.close();
    }
}
