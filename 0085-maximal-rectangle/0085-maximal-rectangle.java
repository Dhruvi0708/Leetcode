class Solution {

    public int maximalRectangle(char[][] matrix) {

        if (matrix.length == 0) return 0;

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] heights = new int[cols];
        int maxArea = 0;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1')
                    heights[j]++;
                else
                    heights[j] = 0;
            }

            maxArea = Math.max(maxArea, largestRectangle(heights));
        }

        return maxArea;
    }

    private int largestRectangle(int[] heights) {

        int n = heights.length;
        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            int left = i;
            int right = i;

            while (left > 0 && heights[left - 1] >= heights[i])
                left--;

            while (right < n - 1 && heights[right + 1] >= heights[i])
                right++;

            int width = right - left + 1;
            maxArea = Math.max(maxArea, width * heights[i]);
        }

        return maxArea;
    }
}