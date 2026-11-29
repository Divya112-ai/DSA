class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int u = requests[j][0];
            int v = requests[j][1];

            int ru = find(u);
            int rv = find(v);

            if (ru == rv) {
                result[j] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rx = find(res[0]);
                int ry = find(res[1]);

                if ((ru == rx && rv == ry) || (ru == ry && rv == rx)) {
                    allowed = false;
                    break;
                }
            }

            result[j] = allowed;
            if (allowed) {
                union(ru, rv);
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int a, int b) {
        if (rank[a] < rank[b]) {
            parent[a] = b;
        } else if (rank[a] > rank[b]) {
            parent[b] = a;
        } else {
            parent[b] = a;
            rank[a]++;
        }
    }
}
