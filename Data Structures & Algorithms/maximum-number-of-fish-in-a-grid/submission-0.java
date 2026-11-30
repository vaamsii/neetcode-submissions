class Solution {
    public int findMaxFish(int[][] grid) {
        int maxFish = 0;

        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] != 0){
                    maxFish = Math.max(maxFish, dfs(grid, row, col));
                }
            }
        }

        return maxFish;
    }
    public int dfs(int[][] grid, int row, int col){
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] == 0){
            return 0;
        }

        int fish = grid[row][col];

        grid[row][col] = 0;

        return fish + dfs(grid, row + 1, col)
        + dfs(grid, row - 1, col)
        + dfs(grid, row, col + 1)
        + dfs(grid, row, col - 1);
    }
}
