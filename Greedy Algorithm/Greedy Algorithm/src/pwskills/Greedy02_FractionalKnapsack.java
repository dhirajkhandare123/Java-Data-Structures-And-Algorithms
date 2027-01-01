
package pwskills;

import java.util.Arrays;

public class Greedy02_FractionalKnapsack {

    public static void main(String[] args) {

        Item[] items = {
                new Item(60, 10),
                new Item(100, 20),
                new Item(120, 30)
        };

        int capacity = 50;

        double result = fractionalKnapsack(capacity, items);

        System.out.println("Maximum Profit: " + result);
    }

    static double fractionalKnapsack(int capacity, Item[] items) {

        // Sort according to profit/weight ratio (descending)
        Arrays.sort(items, (a, b) ->
                Double.compare(
                        (double) b.profit / b.weight,
                        (double) a.profit / a.weight
                )
        );

        double totalProfit = 0;

        for (Item item : items) {

            if (capacity == 0) {
                break;
            }

            // Take complete item
            if (item.weight <= capacity) {

                totalProfit += item.profit;
                capacity -= item.weight;

            } else {

                // Take fractional item

                totalProfit = totalProfit + (double)(item.profit/item.weight) * capacity;

                capacity = 0;
            }
        }

        return totalProfit;
    }
}

class Item {

    int profit;
    int weight;

    public Item(int profit, int weight) {
        this.profit = profit;
        this.weight = weight;
    }
}
