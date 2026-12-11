class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // left[i]: smallest end-exclusive index in t where s[0..i-1] fits
        int[] left = new int[n + 1];
        left[0] = 0;
        int tIdx = 0;
        for (int i = 1; i <= n; i++) {
            char target = s.charAt(i - 1);
            while (tIdx < m && t.charAt(tIdx) != target) {
                tIdx++;
            }
            if (tIdx < m) {
                tIdx++;
                left[i] = tIdx;
            } else {
                left[i] = m + 1;
            }
        }

        // Already a subsequence with 0 replacements
        if (left[n] <= m) {
            return true;
        }

        // right[i]: largest start-inclusive index in t where s[i..n-1] fits
        int[] right = new int[n + 1];
        right[n] = m;
        int maxAllowed = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char target = s.charAt(i);
            while (maxAllowed >= 0 && t.charAt(maxAllowed) != target) {
                maxAllowed--;
            }
            if (maxAllowed >= 0) {
                right[i] = maxAllowed;
                maxAllowed--;
            } else {
                right[i] = -1;
            }
        }

        // Check if replacing s[k] allows matching s[0..k-1] before s[k+1..n-1]
        for (int k = 0; k < n; k++) {
            if (left[k] < m && left[k] < right[k + 1]) {
                return true;
            }
        }

        return false;
    }
}
