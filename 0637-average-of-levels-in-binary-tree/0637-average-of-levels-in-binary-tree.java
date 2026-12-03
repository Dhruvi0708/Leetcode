class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();

        int h = height(root);

        for (int i = 1; i <= h; i++) {
            double[] arr = new double[2];
            getLevel(root, i, arr);
            ans.add(arr[0] / arr[1]);
        }

        return ans;
    }

    int height(TreeNode root) {
        if (root == null)
            return 0;

        return 1 + Math.max(height(root.left), height(root.right));
    }

    void getLevel(TreeNode root, int level, double[] arr) {
        if (root == null)
            return;

        if (level == 1) {
            arr[0] += root.val;
            arr[1]++;
            return;
        }

        getLevel(root.left, level - 1, arr);
        getLevel(root.right, level - 1, arr);
    }
}