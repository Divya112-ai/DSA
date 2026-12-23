import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            
            // Number of valid starting positions * Number of valid ending positions
            long leftChoices = i - lastSeen[charIdx];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            // Update the last seen index for this character
            lastSeen[charIdx] = i;
        }
        
        return totalAppeal;
    }
}
