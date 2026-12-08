class Solution {
    int[] parent;
    int[] rank;

    public int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1)
            return -1;

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        int count = n;

        for (int[] edge : connections) {
            int u = find(edge[0]);
            int v = find(edge[1]);

            if (u != v) {
                if (rank[u] < rank[v])
                    parent[u] = v;
                else if (rank[u] > rank[v])
                    parent[v] = u;
                else {
                    parent[v] = u;
                    rank[u]++;
                }

                count--;
            }
        }

        return count - 1;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }
}