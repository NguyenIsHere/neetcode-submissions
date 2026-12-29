class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    move(grid, i, j, rows, cols);
                }
            }
        }

        return count;
    }

    private void move(char[][] grid, int r, int c, int rows, int cols) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == '0')
            return;

        grid[r][c] = '0';

        move(grid, r, c + 1, rows, cols);
        move(grid, r + 1, c, rows, cols);
        move(grid, r, c - 1, rows, cols);
        move(grid, r - 1, c, rows, cols);
    }
}
