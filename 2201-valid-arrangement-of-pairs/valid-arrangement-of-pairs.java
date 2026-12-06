
class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, Stack<Integer>> adj = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate in/out degree
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        // Construct answer
        int[][] ans = new int[pairs.length][2];

        int idx = 0;

        for (int i = path.size() - 1; i > 0; i--) {
            ans[idx][0] = path.get(i);
            ans[idx][1] = path.get(i - 1);
            idx++;
        }

        return ans;
    }

    void dfs(int node) {
        Stack<Integer> edges = adj.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.pop();
            dfs(next);
        }

        path.add(node);
    }
}
