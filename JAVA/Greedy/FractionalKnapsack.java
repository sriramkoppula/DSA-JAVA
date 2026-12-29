package JAVA.Greedy;

import java.util.Arrays;

class Item {
    int weight;
    int value;

    Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
    }
}

public class FractionalKnapsack {
    public static void main(String[] args) {
        int capacity = 50;

        Item[] items = {
            new Item(10, 60),
            new Item(20, 100),
            new Item(30, 120)
        };

        Arrays.sort(items, (a, b) -> {
            double ratioA = (double) a.value / a.weight;
            double ratioB = (double) b.value / b.weight;

            return Double.compare(ratioB, ratioA);
        });

        double totalValue = 0;

        for (Item item : items) {
            if (capacity >= item.weight) {
                totalValue += item.value;
                capacity -= item.weight;
            } else {
                totalValue += ((double) item.value / item.weight) * capacity;
                break;
            }
        }

        System.out.println("Maximum Value: " + totalValue);
    }
}