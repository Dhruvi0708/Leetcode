class Solution {
    int[] parent;
    int[] rank;

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);

                if (map.containsKey(email))
                    union(i, map.get(email));
                else
                    map.put(email, i);
            }
        }

        Map<Integer, List<String>> merged = new HashMap<>();

        for (String email : map.keySet()) {
            int root = find(map.get(email));

            merged.putIfAbsent(root, new ArrayList<>());
            merged.get(root).add(email);
        }

        List<List<String>> ans = new ArrayList<>();

        for (int root : merged.keySet()) {
            List<String> list = merged.get(root);

            Collections.sort(list);
            list.add(0, accounts.get(root).get(0));

            ans.add(list);
        }

        return ans;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    void union(int a, int b) {
        int u = find(a);
        int v = find(b);

        if (u == v)
            return;

        if (rank[u] < rank[v])
            parent[u] = v;
        else if (rank[u] > rank[v])
            parent[v] = u;
        else {
            parent[v] = u;
            rank[u]++;
        }
    }
}