import java.util.ArrayDeque;
import java.util.Deque;

/**
Since this is an undirected graph and it is mainly about connectivity (provinces), we can use union find algorithm to find the components of vertex

1 - 2
3

0 - 1
2

parents    0   0   2    (parent of each vertex at beginning is itself)
                   i
rank       2   1   1    (rank at beginning is 1 for each node)

initialize count with length of isConnected. Everytime we union, decrement count by 1
count = 2

i = 1
j = 3

run two nested loop to check the connections of all vertices
    out loop run from  i = 0 to last index
        inner loop run from i+ 1 to last index
            if connected -> union them by ranking
                find representative vertex using find()


find(x)
    while runs as long as parent[x] != x (when they are equal, we are at root vertice)
        use recursion to look for root vertice and return it

union(a,b)
    use find to find a and b root nodes
    if they are in the same node, return
        if not, add the one with lower rank and child of the one with higher rank
                if rank a == rank b -> add a as parent of b and increment rank a
        count--


return count 2 which is the number of connected components

Time complexity: O(n^2 * alpha(n))
Space complexity: O(n)
*/
public class Leetcode547 {
    int[] parents;
    int[] rank;
    int count;

    public int findCircleNum(int[][] isConnected) {
        parents = new int[isConnected.length];
        rank = new int[isConnected.length];
        count = isConnected.length;

        for(int i = 0; i < parents.length; i++) {
            parents[i] = i;
            rank[i] = 1;
        }

        for(int i = 0; i < isConnected.length; i++) {
            for(int j = i + 1; j < isConnected.length; j++) {
                if(isConnected[i][j] == 1) {
                    union(i,j);
                }
            }
        }

        return count;
    }

    private int find(int x) {
        if(x == parents[x]) {
            return x;
        }
        
        return find(parents[x]);
    }

    private void union(int a, int b){
        int ra = find(a);
        int rb = find(b);

        if(ra == rb) {
            return;
        }

        if(rank[ra] > rank[rb]) {
            parents[rb] = ra;
        } else if (rank[ra] < rank[rb]) {
            parents[ra] = rb;
        } else {
            parents[rb] = ra;
            rank[ra]++;
        }

        count--;
    }


     public int findCircleNumDFS(int[][] isConnected) {
        int count = 0;
        int[] visited = new int[isConnected.length];

        for(int i = 0; i < isConnected.length; i++) {
            if(visited[i] == 1) {
                continue;
            }

            dfs(isConnected, visited, i);
            count++;
        }

        return count;
    }

    private void dfs(int[][] isConnected, int[] visited, int i) {
        if(visited[i] == 1) {
            return;
        }

        visited[i] = 1;

        for(int j = 0; j < isConnected.length; j++) {
            if(isConnected[i][j] == 0) {
                continue;
            }
            dfs(isConnected, visited, j);
        }
    }
    
    public int findCircleNumBFS(int[][] isConnected) {
        int count = 0;
        int[] visited = new int[isConnected.length];

        for(int i = 0; i < isConnected.length; i++) {
            if(visited[i] == 1) {
                continue;
            }

            bfs(isConnected, visited, i);
            count++;
        }

        return count;
    }
    private void bfs(int[][] isConnected, int[] visited, int x) {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(x);

        while(!queue.isEmpty()) {
            int size = queue.size();

            for(int i = 0; i < size; i++) {
                int cur = queue.poll();

                for(int j = 0; j < isConnected.length; j++) {
                    if(isConnected[cur][j] == 0 || visited[j] == 1) {
                        continue;
                    }
                        queue.offer(j);
                        visited[j] = 1;
                }
            }
        }
    }
}