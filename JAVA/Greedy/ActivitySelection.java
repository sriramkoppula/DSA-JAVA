package JAVA.Greedy;

public class ActivitySelection {
    public static void main(String[] args) {
        int[] start = {1, 2, 4, 6, 8};
        int[] end = {3, 5, 6, 8, 9};

        int count = 1;
        int lastEnd = end[0];

        System.out.println("Selected activity: 0");

        for (int i = 1; i < start.length; i++) {
            if (start[i] >= lastEnd) {
                count++;
                lastEnd = end[i];
                System.out.println("Selected activity: " + i);
            }
        }

        System.out.println("Total activities: " + count);
    }
}