import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long[] x=new long[n];
        ArrayList<Integer> idx=new ArrayList<>();
        for (int i=0; i<n; i++) {
            x[i]=sc.nextLong();
            idx.add(i);
        }
        Collections.sort(idx, (a, b) -> Long.compare(x[a], x[b]));
        long best=Long.MAX_VALUE;
        int p=0;
        int q=0;
        for (int i=0; i+1<n; i++) {
            int a=idx.get(i);
            int b=idx.get(i+1);
            long d=x[b]-x[a];
            if (d<best) {
                best=d;
                p=Math.min(a, b)+1;
                q=Math.max(a, b)+1;
            }
        }
        System.out.println(best);
        System.out.println(p + " " + q);
    }
}