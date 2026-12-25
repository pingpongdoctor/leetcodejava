import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
Use Dijkstra algorithm to find the shortest path to all nodes, the longest path is the result for this problem since it show how much time to reach all nodes if there are no nodes unreachable.
To solve this problem, we need a heap that store the nodes with shortest distance. The dist array to store the shortest distance from a provided node (k) to a specific node. We need to build an adjacency list which stores direct neighbors of each nodes and the cost to get to them.

Time complexity: O(V for processing each node + E for looping through edges + 2ElogV for push and pop E time, it is logE but since E <= V^2 so logE <= logV^2 = 2logV so we turn logE to logV in the worst scenario)
Space complexity: 0(V + E)

Use Bellman-Ford: relax every edge up to n - 1 rounds to find the shortest distance from k to every node.
An nth round checks for a negative cycle reachable from k. Stop early if a round changes nothing.
The answer is the largest shortest distance, or -1 if any node is unreachable.

Time complexity: O(V * E)
Space complexity: O(V) for dist
*/

public class Leetcode743 {
    public int networkDelayTimeDijkstra(int[][] times, int n, int k) {
        List<List<int[]>> list = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            list.add(new ArrayList<>());
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        for(int[] time : times) {
            int a = time[0];
            int b = time[1];
            int w = time[2];
            list.get(a).add(new int[]{b,w});
        }

        PriorityQueue<int[]> min = new PriorityQueue<>((a,b)->a[0] - b[0]);
        min.offer(new int[]{0,k});
        dist[k] = 0;

        while(!min.isEmpty()) {
            int[] cur = min.poll();
            int d = cur[0];
            int cn = cur[1];
            if(d > dist[cn]) {
                continue;
            }
            for(int[] ele : list.get(cn)) {
                int nd = d + ele[1];
                int neighborNode = ele[0];
                if(nd < dist[neighborNode]) {
                    dist[neighborNode] = nd;
                    min.offer(new int[]{nd,neighborNode});
                }
            }
        }

        int max = 0;
        for(int i = 1; i < dist.length; i++) {
            if(dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, dist[i]);
        }
        return max;
    }

    public int networkDelayTimeBellmanFord(int[][] times, int n, int k) {
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        int[] prev = new int[n+1];
        prev[k] = k;

        boolean update = false;
        for(int i = 1; i <= n; i++) {
            for(int[] time : times) {
                int u = time[0];
                if(dist[u] == Integer.MAX_VALUE) {
                    continue;
                }
                int v = time[1];
                int w = time[2];
                int d = dist[u] + w;
                if(d < dist[v]) {
                    dist[v] = d;
                    prev[v] = u;
                    update = true;
                }
            }
            if(update == false) {
                break;
            }
            update = false;
        }

        int max = Integer.MIN_VALUE;
        for(int i = 1; i < dist.length; i++) {
            int cur = dist[i];
            if(cur == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, cur);
        }
        return max;
    }
}