import java.util.ArrayList;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Double> list = new ArrayList<>();
        int count = 0;
        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            double num = sc.nextDouble();
            if (num < 0) {
                count++;
                sum += num;
            }
            list.add(num);
        }
        System.out.printf("%d %.2f", count, sum);
    }
}