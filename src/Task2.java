import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String word = sc.next();
            list.add(word);
        }
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).startsWith("A")) {
                count++;
            }
        }
        System.out.println(count);
    }
}