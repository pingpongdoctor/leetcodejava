import java.util.ArrayList;
import java.util.List;

/**
If we are asked to check if cells can reach a set of targets, start from the set of targets and traverse backward to see which cells can be reached from these targets. The condition to reach backward must be reversed.
time complexity: O(m*n)
space complexity: O(m*n)
*/

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();

        int m = heights.length;
        int n = heights[0].length;
        int[][] pacific = new int[m][n];
        int[][] atlantic = new int[m][n];

        for(int r = 0; r < m; r++) {
            dfs(heights,r,0,pacific);
            dfs(heights,r,n-1,atlantic);
        }

        for(int c = 0; c < n; c++) {
            dfs(heights,0,c,pacific);
            dfs(heights,m-1,c,atlantic);
        }

        for(int r = 0; r < m; r++) {
            for(int c = 0; c < n; c++) {
                if(pacific[r][c] == 1 && atlantic[r][c] == 1) {
                    List<Integer> arr = new ArrayList<>();
                    arr.add(r);
                    arr.add(c);
                    result.add(arr);
                }
            }
        }

        return result;
    }

    private void dfs(int[][] heights, int r, int c, int[][] seen){
        int m = heights.length;
        int n = heights[0].length;
        if(r < 0 || c < 0 || r > m - 1 || c > n - 1 || seen[r][c] == 1) {
            return;
        }
        seen[r][c] = 1;
        int[][] ns = new int[][]{{r+1, c},{r-1, c},{r, c+1},{r, c-1}};

        for(int[] ne : ns){
            int x = ne[0];
            int y = ne[1];
            if(x < 0 || y < 0 || x > m - 1 || y > n - 1 || seen[x][y] == 1|| heights[r][c] > heights[x][y]) {
                continue;
            }
            dfs(heights, x, y, seen);
        }
    }
}