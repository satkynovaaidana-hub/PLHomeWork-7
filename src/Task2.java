import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = in.next();
        }

        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty() && words[i].charAt(0) == 'A') {
                count++;
            }
        }

        System.out.println(count);
    }
}
