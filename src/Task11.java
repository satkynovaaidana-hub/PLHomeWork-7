import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        Collections.sort(list);
        StringBuilder sb=new StringBuilder();
        for (int i=0; i<list.size(); i++) {
            sb.append(list.get(i)).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}