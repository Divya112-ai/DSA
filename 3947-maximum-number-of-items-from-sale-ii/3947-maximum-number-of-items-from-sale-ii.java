import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        long[] freq = new long[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // multiplesCount[f] = total items whose factor is a multiple of f
        long[] multiplesCount = new long[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            for (int mult = f; mult <= maxFactor; mult += f) {
                multiplesCount[f] += freq[mult];
            }
        }

        // Store {price, maxFreeCopies} for each item
        long[][] entries = new long[n][2];
        for (int i = 0; i < n; i++) {
            int f = items[i][0];
            long price = items[i][1];
            long maxFree = multiplesCount[f] - 1; // exclude item i itself
            entries[i][0] = price;
            entries[i][1] = maxFree;
        }

        // Sort by price ascending: each copy bought up to maxFree gives 2 items (1 bought + 1 free)
        Arrays.sort(entries, Comparator.comparingLong(a -> a[0]));

        long totalItems = 0;
        long remainingBudget = budget;

        for (long[] entry : entries) {
            long price = entry[0];
            long maxFree = entry[1];

            // Buying 1 copy gives 2 items (1 purchased + 1 free) as long as we haven't
            // exhausted maxFree. Worth it if price <= 2 * minPrice.
            if (maxFree > 0 && price <= 2 * minPrice && remainingBudget >= price) {
                long copiesToBuy = Math.min(maxFree, remainingBudget / price);
                remainingBudget -= copiesToBuy * price;
                totalItems += copiesToBuy * 2;
            }
        }

        // Spend all remaining budget on the cheapest item (1 item per minPrice)
        totalItems += remainingBudget / minPrice;

        return (int) totalItems;
    }
}
