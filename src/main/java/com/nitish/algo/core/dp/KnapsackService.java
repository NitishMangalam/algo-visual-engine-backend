package com.nitish.algo.core.dp;

import com.nitish.algo.model.Item;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KnapsackService {

    public int solveKnapsack(int capacity, List<Item> items) {
        int n = items.size();
        // dp[i][w] will store the maximum value that can be attained
        // with a weight limit 'w' using items from the first 'i' items.
        int[][] dp = new int[n + 1][capacity + 1];

        // Build table dp[][] in bottom-up manner
        for (int i = 1; i <= n; i++) {
            Item currentItem = items.get(i - 1);
            for (int w = 1; w <= capacity; w++) {
                if (currentItem.getWeight() <= w) {
                    // We have two choices:
                    // 1. Include the item: current value + value of remaining capacity
                    // 2. Exclude the item: value from the previous row for the same capacity
                    dp[i][w] = Math.max(
                            currentItem.getValue() + dp[i - 1][w - currentItem.getWeight()],
                            dp[i - 1][w]
                    );
                } else {
                    // Item is too heavy, can't include it
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // The bottom-right corner contains the maximum value
        return dp[n][capacity];
    }
}