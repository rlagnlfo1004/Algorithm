import java.util.*;

class Solution {
    
    static List<Integer>[] edge;

    public int solution(int n, int[][] wires) {
        edge = new ArrayList[n + 1];
        for(int i = 0; i <= n; i++) edge[i] = new ArrayList<>();
        for(int i = 0; i < wires.length; i++) {
            int a = wires[i][0], b = wires[i][1];
            edge[a].add(b);
            edge[b].add(a);
        }
        
        int min = n;
        for(int i = 0; i < wires.length; i++) {
            int tmp = bfs(wires[i][0], wires[i][1], n);
            min = Math.min(min, Math.abs(n - 2 * tmp));
        }
        return min;
    }
    
    private int bfs(int e1, int e2, int n) {
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n + 1];
        int count = 1;
        
        q.add(e1);
        visited[e1] = true;
        visited[e2] = true;
        
        while(!q.isEmpty()) {
            int now = q.poll();
            for(int next : edge[now]) {
                if(!visited[next]) {
                    count++;
                    visited[next] = true;
                    q.add(next);
                }
            }
        }
        return count;
    }
}