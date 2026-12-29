package JAVA.Greedy;

import java.util.*;

public class NMeetings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] start = new int[n];
        int[] end = new int[n];

        for (int i = 0; i < n; i++) {
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();
        }

        // Store meeting indexes
        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        // Sort by ending time
        Arrays.sort(order, (a, b) ->
            Integer.compare(end[a], end[b])
        );

        int count = 0;
        int lastEnd = -1;

        System.out.print("Selected meetings: ");

        for (int idx : order) {
            if (count == 0 || start[idx] >= lastEnd) {
                count++;
                lastEnd = end[idx];

                System.out.print((idx + 1) + " ");
            }
        }

        System.out.println();
        System.out.println("Maximum meetings: " + count);

        sc.close();
    }
}