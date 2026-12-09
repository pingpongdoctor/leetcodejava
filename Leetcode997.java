import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
Track indegree and outdegree vertices. The vertex that has no outdegree vertices and n-1 indegree vertices (n is the total number of vertices) is the one satisfying the 2 requrements of the problem description.
Time complexity: 0(n+k) with k is the number of element in trust
Space complexity: 0(n+k) with k is the number of element in trust

Space can be optimized to n if we use static arrays to count frequency of vertices insteading of saving the vertices themselve.
*/

public class Leetcode997 {
    public int findJudge(int n, int[][] trust) {
        Map<Integer, List<Integer>> adjacencyMap = new HashMap<>();
        Map<Integer, List<Integer>> inDegreeMap = new HashMap<>();

        for(int i = 1; i <= n; i++) {
            adjacencyMap.put(i, new ArrayList<Integer>());
            inDegreeMap.put(i, new ArrayList<Integer>());
        }
        
        for(int[] pair : trust) {
            int a = pair[0];
            int b = pair[1];

            adjacencyMap.get(a).add(b);
            inDegreeMap.get(b).add(a);
        }

        for(int i = 1; i <= n; i++) {
            if(adjacencyMap.get(i).isEmpty() && inDegreeMap.get(i).size() == n - 1) {
                return i;
            }
        }

        return -1;
    }
}