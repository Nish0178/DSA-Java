import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Give every ungrouped item a unique group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Item graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Group graph
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Cross-group dependency
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort items
        List<Integer> itemOrder =
                topologicalSort(itemGraph, itemIndegree);

        // Topological sort groups
        List<Integer> groupOrder =
                topologicalSort(groupGraph, groupIndegree);

        // Cycle detected
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // Put items in their respective groups
        List<List<Integer>> itemsByGroup = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }

        // Build final answer
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : itemsByGroup.get(g)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    private List<Integer> topologicalSort(
            List<List<Integer>> graph,
            int[] indegree) {

        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < graph.size(); i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int u = queue.poll();
            order.add(u);

            for (int v : graph.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order;
    }
}