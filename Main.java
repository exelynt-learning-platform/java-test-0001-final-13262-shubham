public class Main {
    public static void main(String[] args) {
        int n = 5;

        // Upper half (including middle)
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int s = n; s > i; s--) {
                System.out.print(" ");
            }
            // Print stars
            if (i == 1) {
                System.out.print("*");
            } else {
                System.out.print("*");
                for (int s = 1; s < (2 * i - 2); s++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int s = n; s > i; s--) {
                System.out.print(" ");
            }
            // Print stars
            if (i == 1) {
                System.out.print("*");
            } else {
                System.out.print("*");
                for (int s = 1; s < (2 * i - 2); s++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
