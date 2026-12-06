import java.util.ArrayList;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            list.add(num);
            if (num < min) {
                min = num;
            }
        }
        int m = min / 2;
        for (int i = 0; i < list.size(); i++) {
            System.out.print((list.get(i) - m) + " ");
        }
    }
}