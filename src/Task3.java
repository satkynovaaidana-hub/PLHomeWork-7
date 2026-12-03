import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();

        int[] first = new int[n];
        for (int i = 0; i < n; i++) {
            first[i] = in.nextInt();
        }

        int[] second = new int[m];
        for (int i = 0; i < m; i++) {
            second[i] = in.nextInt();
        }

        int[] combined = new int[n + m];
        for (int i = 0; i < n; i++) {
            combined[i] = first[i];
        }
        for (int i = 0; i < m; i++) {
            combined[n + i] = second[i];
        }

        for (int i = 0; i < combined.length; i++) {
            System.out.print(combined[i]);
            if (i < combined.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}