class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(start + j);
                if (from != to && !canReplace[from][to]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}
