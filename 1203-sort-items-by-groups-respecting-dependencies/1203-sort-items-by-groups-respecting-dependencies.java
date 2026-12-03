import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Give each ungrouped item (-1) its own unique group ID
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // prev must come before curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                // If they belong to different groups, group[prev] must come before group[curr]
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupInDegree[group[curr]]++;
                }
            }
        }

        // Topological sort for items and groups
        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, totalGroups);

        // Cycle detected in either graph
        if (sortedItems.size() < n || sortedGroups.size() < totalGroups) {
            return new int[0];
        }

        // Bucket sorted items by their group
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int g = 0; g < totalGroups; g++) {
            groupToItems.put(g, new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupToItems.get(group[item]).add(item);
        }

        // Assemble final answer in group topological order
        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : groupToItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}
