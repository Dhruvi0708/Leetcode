class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map
            = new TreeMap<>();

        dfs(root, 0, 0, map);

        List<List<Integer>> ans = new ArrayList<>();

        for (var rows : map.values()) {
            List<Integer> list = new ArrayList<>();

            for (var pq : rows.values()) {
                while (!pq.isEmpty())
                    list.add(pq.poll());
            }

            ans.add(list);
        }

        return ans;
    }

    void dfs(TreeNode root, int row, int col,
             TreeMap<Integer, TreeMap<Integer,
             PriorityQueue<Integer>>> map) {

        if (root == null)
            return;

        map.putIfAbsent(col, new TreeMap<>());
        map.get(col).putIfAbsent(row, new PriorityQueue<>());
        map.get(col).get(row).add(root.val);

        dfs(root.left, row + 1, col - 1, map);
        dfs(root.right, row + 1, col + 1, map);
    }
}