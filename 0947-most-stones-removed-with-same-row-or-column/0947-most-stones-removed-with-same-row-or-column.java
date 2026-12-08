class Solution {
    int[] parent;
    int[] rank;

    public int removeStones(int[][] stones) {
        int n = stones.length;
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        Map<Integer, Integer> row = new HashMap<>();
        Map<Integer, Integer> col = new HashMap<>();

        int count = n;

        for (int i = 0; i < n; i++) {
            int r = stones[i][0];
            int c = stones[i][1];

            if (row.containsKey(r)) {
                if (union(i, row.get(r)))
                    count--;
            } else {
                row.put(r, i);
            }

            if (col.containsKey(c)) {
                if (union(i, col.get(c)))
                    count--;
            } else {
                col.put(c, i);
            }
        }

        return n - count;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    boolean union(int a, int b) {
        int u = find(a);
        int v = find(b);

        if (u == v)
            return false;

        if (rank[u] < rank[v])
            parent[u] = v;
        else if (rank[u] > rank[v])
            parent[v] = u;
        else {
            parent[v] = u;
            rank[u]++;
        }

        return true;
    }
}