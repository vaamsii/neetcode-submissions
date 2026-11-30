class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>(); 
        int mins = 0;
        int fresh = 0;

        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == 2){
                    queue.offer(new int[]{row, col});
                }
                else if(grid[row][col] == 1){
                    fresh++;
                }
            }
        }

        while(!queue.isEmpty() && fresh != 0){
            int size = queue.size();
        

            for(int i =0; i < size; i++){
                int[] current = queue.poll();
                int row = current[0];
                int col = current[1];

                if(row - 1 >= 0 && grid[row - 1][col] == 1){
                    grid[row - 1][col] = 2;
                    fresh--;
                    queue.offer(new int[]{row - 1, col});
                }
                if(row + 1 < grid.length && grid[row + 1][col] == 1){
                    grid[row + 1][col] = 2;
                    fresh--;
                    queue.offer(new int[]{row + 1, col});
                }
                if(col - 1 >= 0 && grid[row][col - 1] == 1){
                    grid[row][col - 1] = 2;
                    fresh--;
                    queue.offer(new int[]{row, col - 1});
                }
                if(col + 1 < grid[0].length && grid[row][col + 1] == 1){
                    grid[row][col + 1] = 2;
                    fresh--;
                    queue.offer(new int[]{row, col + 1});
                }
            }
            mins++;
        }

        if(fresh == 0){
            return mins;
        }
        return -1;
    }
}
