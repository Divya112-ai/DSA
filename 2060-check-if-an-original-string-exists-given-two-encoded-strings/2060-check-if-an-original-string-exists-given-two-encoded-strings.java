
import java.util.*;

class Solution {

    Map<String, Boolean> dp = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        // Both strings are completely processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Memoization key
        String key = i + "," + j + "," + diff;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        boolean result = false;

        // Case 1: Read digits from s1
        if (i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 2: Read digits from s2
        if (!result && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 3: s1 has extra unmatched characters
        if (!result && diff > 0 &&
            j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1);
        }

        // Case 4: s2 has extra unmatched characters
        if (!result && diff < 0 &&
            i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Case 5: Both letters must match
        if (!result && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                result = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        dp.put(key, result);

        return result;
    }
}
