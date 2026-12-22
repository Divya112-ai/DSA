import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        
        // 1. Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // 2. Collect frequencies of distinct characters present in s
        List<Integer> counts = new ArrayList<>();
        for (int count : freq) {
            if (count > 0) {
                counts.add(count);
            }
        }
        
        // 3. If distinct characters <= k, no deletions are needed
        int distinct = counts.size();
        if (distinct <= k) {
            return 0;
        }
        
        // 4. Sort frequencies ascending and remove the (distinct - k) smallest ones
        Collections.sort(counts);
        int deletions = 0;
        for (int i = 0; i < distinct - k; i++) {
            deletions += counts.get(i);
        }
        
        return deletions;
    }
}
