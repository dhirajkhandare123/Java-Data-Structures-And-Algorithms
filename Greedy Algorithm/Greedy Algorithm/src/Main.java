//import pwskills.Item;

import java.util.Arrays;

public class Main {
    static void main(String[] args) {
        Item[] items = {
                new Item(60, 10),
                new Item(100, 20),
                new Item(120, 30)
        };

        int capacity = 50;

        double result = fractionalKnapsack(items, capacity);

        System.out.println("Maximum Profit: " + result);
    }

    static class Item{
        int price;
        int weight;

        Item(int price, int weight){
            this.price = price;
            this.weight = weight;
        }
    }

    static double fractionalKnapsack(Item [] items, int capacity){
        Arrays.sort(items, (a,b)->{
            return Double.compare((double)b.price/b.weight, (double)a.price/a.weight);
        });

        double totalProfit = 0;

        for(Item item : items){
            if(capacity == 0) break;

            if(item.weight <= capacity){
                totalProfit = totalProfit + item.price;
                capacity = capacity - item.weight;
            }
            else{
                double fraction = (double) capacity / item.weight;
                totalProfit = totalProfit + item.price * fraction;
                capacity = 0;
            }
        }

        return totalProfit;
    }
}