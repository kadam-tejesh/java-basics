public class patterns {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        // pattern
        System.out.println();
        for (int i = 1; i <= 5; i++) {
            for (int j = i + 1; j <= i + 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 1; i < 7; i++) {
            for (int j = 1; j < 7; j++) {
                System.out.print(+i + j + " ");
            }
            System.out.println();
        }
        System.out.println();
        int k = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(k + " ");
                k++;
            }
            System.out.println();
        }
        System.out.println();

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
        int n = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(n + " ");
                n++;
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 6 - i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        for (int i = 5; i >= 1; i--) {
            // Print leading spaces
            for (int s = 0; s < 5 - i; s++) {
                System.out.print("  "); // Two spaces for better alignment
            }
            // Print numbers from i to 1
            for (int j = i; j >= 1; j--) {
                System.out.print("*");
            }

            System.out.println();
        }
        for(int i=0;i<5;i++)
        {
            System.out.println(" ".repeat(i)+"*".repeat(5-i));
        }

        for(int i=0;i<5;i++)
        {
            System.out.println(" ".repeat(5-i)+"*".repeat(i));
        }
    }
}
