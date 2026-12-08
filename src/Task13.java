import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        for (int i=0; i<n; i++) {
            list.add(sc.nextInt());
        }
        Collections.sort(list);
        int[] res=new int[n];
        int left=0;
        int right=n-1;
        for (int i=0; i<n; i++) {
            if (i%2==0) {
                res[left++]=list.get(i);
            } else {
                res[right--]=list.get(i);
            }
        }
        StringBuilder sb=new StringBuilder();
        for (int i=0; i<n; i++) {
            sb.append(res[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}