import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> odd=new ArrayList<>();
        ArrayList<Integer> even=new ArrayList<>();
        for (int i=0; i<n; i++) {
            int num=sc.nextInt();
            if (num%2!=0) {
                odd.add(num);
            } else {
                even.add(num);
            }
        }
        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());
        StringBuilder sb=new StringBuilder();
        for (int x : odd) {
            sb.append(x).append(" ");
        }
        for (int x : even) {
            sb.append(x).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}