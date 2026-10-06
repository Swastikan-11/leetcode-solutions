class Solution {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        int[] ans = new int[n];
        int[] count = new int[n];
        java.util.List<Integer>[] graph = new java.util.ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new java.util.ArrayList<>();
            count[i] = 1;
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }
        dfs1(0, -1, graph, count, ans);
        dfs2(0, -1, graph, count, ans, n);
        return ans;
    }
    private void dfs1(int node, int parent, java.util.List<Integer>[] graph, int[] count, int[] ans) {
        for (int next : graph[node]) {
            if (next == parent) continue;
            dfs1(next, node, graph, count, ans);
            count[node] += count[next];
            ans[node] += ans[next] + count[next];
        }
    }
    private void dfs2(int node, int parent, java.util.List<Integer>[] graph, int[] count, int[] ans, int n) {
        for (int next : graph[node]) {
            if (next == parent) continue;
            ans[next] = ans[node] - count[next] + (n - count[next]);
            dfs2(next, node, graph, count, ans, n);
        }
    }
}
