class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] ans = new int[m][n];

        
        int[][] prefix = new int[m][n + 1];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                prefix[i][j + 1] = prefix[i][j] + mat[i][j];
            }
        }

        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int sum = 0;

                int rowStart = Math.max(0, i - k);
                int rowEnd = Math.min(m - 1, i + k);

                int colStart = Math.max(0, j - k);
                int colEnd = Math.min(n - 1, j + k);

                
                for (int r = rowStart; r <= rowEnd; r++) {
                    sum += prefix[r][colEnd + 1] - prefix[r][colStart];
                }

                ans[i][j] = sum;
            }
        }

        return ans;
    }
}