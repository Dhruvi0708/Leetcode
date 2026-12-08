class Solution {
    int[] parent = new int[26];

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        for (int i = 0; i < 26; i++)
            parent[i] = i;

        for (int i = 0; i < s1.length(); i++) {
            union(s1.charAt(i) - 'a',
                  s2.charAt(i) - 'a');
        }

        StringBuilder ans = new StringBuilder();

        for (char c : baseStr.toCharArray()) {
            ans.append((char) (find(c - 'a') + 'a'));
        }

        return ans.toString();
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    void union(int a, int b) {
        int u = find(a);
        int v = find(b);

        if (u < v)
            parent[v] = u;
        else
            parent[u] = v;
    }
}