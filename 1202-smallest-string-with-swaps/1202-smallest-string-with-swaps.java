import java.util.*;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        List<Character>[] components = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            components[i] = new ArrayList<>();
        }

        // 1. Connect indices that can be swapped
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // 2. Group characters by connected component root
        for (int i = 0; i < n; i++) {
            int root = find(i);
            components[root].add(s.charAt(i));
        }

        // 3. Sort descending so the smallest character is at the end
        for (List<Character> group : components) {
            group.sort((a, b) -> b - a);
        }

        // 4. Fill each position with the smallest remaining character in its group
        char[] result = s.toCharArray();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            List<Character> group = components[root];
            result[i] = group.remove(group.size() - 1);
        }

        return new String(result);
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
