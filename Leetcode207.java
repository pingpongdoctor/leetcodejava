import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
Kahn Algorithm
Count indegree nodes. BFS to each node. Every time processing a node which stands for a course that can be studied, update the indegree of neighbors. Only courses that can do not have prerequisites can be added to the queue. If the number of courses studied smaller than the total courses, there must be a cycle and courses can not be taken. At the beginning, we need to add all courses that can be learned to the queue.

Time complexity: O(V + E)
Space complexity: O(V + E)
*/

public class Leetcode207 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for(int[] pair :  prerequisites) {
            int course = pair[0];
            int pre = pair[1];
            indegree[course]++;
            list.get(pre).add(course);
        }

        Deque<Integer> queue = new ArrayDeque<>();

        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int count = 0;

        while(!queue.isEmpty()) {
            int size = queue.size();
            for(int i = 0; i < size; i++) {
                int cur = queue.poll();
                List<Integer> neighbors = list.get(cur);
                for(int n : neighbors) {
                    indegree[n]--;
                    if(indegree[n] == 0) {
                        queue.offer(n);
                    }
                }
                count++;
            }
        }

        return count == numCourses;
    }
}