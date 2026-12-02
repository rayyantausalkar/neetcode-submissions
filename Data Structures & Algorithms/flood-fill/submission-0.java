class Solution {
    private final int[][] dimensions = {
        {-1, 0},
        {0, 1},
        {1, 0},
        {0, -1}
    };

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orig = image[sr][sc];
        if (orig == color) return image;
        int m = image.length, n = image[0].length;
        dfs(image, orig, color, sr, sc, m, n);
        return image;
    }

    private void dfs(int[][] image, int orig, int color, int r, int c, int m, int n) {
        if (r < 0 || r >= m || c < 0 || c >= n || image[r][c] != orig) return;
        image[r][c] = color;
        for (int[] dim: dimensions) {
            dfs(image, orig, color, r + dim[0], c + dim[1], m, n);
        }
    }
}