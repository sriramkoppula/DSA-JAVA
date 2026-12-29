package JAVA.Greedy;

import java.util.*;

public class MinimumCoins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] coins = new int[n];

        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        int amount = sc.nextInt();

        Arrays.sort(coins);

        int count = 0;

        for (int i = n - 1; i >= 0; i--) {
            while (amount >= coins[i]) {
                amount -= coins[i];
                count++;
            }
        }

        if (amount == 0) {
            System.out.println("Minimum coins: " + count);
        } else {
            System.out.println("Exact amount cannot be formed.");
        }

        sc.close();
    }
}