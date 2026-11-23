import java.util.ArrayDeque;
import java.util.Queue;

/**
BFS traverse rotten oranges by adding all rotten ones to queue at first. Keeping in mind that rotten oranges that we encouter must be already added into the map, we only add the rotten oranges that have just been turned into rotten from fresh ones in the current iteration. The while loop runs as long as the queue is not empty and the fresh count is greater than 0. The reason we need to check the fresh > 0 for the while loop to run is because the minutes should only be incremented in when there are still fresh oranges that can be spoiled. Minutes are only incremented after each BFS level is finished meaning. For example, 1 orange can spoil 2 oranges close by so the point of time that 2 fresh oranges are spoined and added to queue completely is the time that we can increment the minutes.

Time complexity: O(m*n)
Space complexity: O(m*n)
*/

public class Leetcode994 {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int fresh = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        int minutes = 0;
        for(int r = 0; r < m; r++) {
            for(int c = 0; c < n; c++) {
                if(grid[r][c] == 2) {
                    queue.offer(new int[]{r,c});
                }
                if(grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        while(!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            for(int i = 0; i < size; i++) {
                int[] curRotten = queue.poll();
                int r = curRotten[0];
                int c = curRotten[1];

                int[][] neighbors = new int[][] {{r+1,c},{r,c+1},{r-1,c},{r,c-1}};

                for(int[] neighbor : neighbors) {
                    int x = neighbor[0];
                    int y = neighbor[1];
                    if(x < 0 || y < 0 || x > m - 1 || y > n -1 || grid[x][y] == 0) {
                        continue;
                    }

                    if(grid[x][y] == 1) {
                        grid[x][y] = 2;
                        fresh--;
                        queue.offer(new int[]{x,y});
                    }
                }
            }
            minutes++;
        }

        if(fresh > 0) {
            return -1;
        }
        return minutes;
    }
}