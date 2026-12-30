import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        // Step 1: Count the occurrences of each string
        Map<String, Integer> countMap = new HashMap<>();
        for (String s : arr) {
            countMap.put(s, countMap.getOrDefault(s, 0) + 1);
        }

        // Step 2: Iterate in original order to find the k-th string with count == 1
        for (String s : arr) {
            if (countMap.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        // Step 3: Fewer than k distinct strings found
        return "";
    }
}
