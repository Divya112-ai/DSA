import java.util.*;

class Solution {
    private final Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private final List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> inDeg = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outDeg.entrySet()) {
            int node = entry.getKey();
            int out = entry.getValue();
            int in = inDeg.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        dfs(start);
        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }
        return result;
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.removeFirst();
            dfs(v);
        }
        path.add(u);
    }
}
