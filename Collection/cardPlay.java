package Collection;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class cardPlay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int step = sc.nextInt();

        for (int i = 0; i < step; i++){
            Queue<Integer> queue = new ArrayDeque<>();
            int n = sc.nextInt();
            queue.add(n);

            for (int j = 0; j < n; j++){
                int top = queue.element();
                queue.remove();
                queue.add(top);
                System.out.println(queue);
            }
        }


    }
}
