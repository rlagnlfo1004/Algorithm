import java.util.*;

class Solution {
    List<List<Integer>> graph;
    int n, answer;
    
    public int solution(int n, int[][] wires) {
        
        this.n = n;
        answer = n;
        
        graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for(int[] w : wires) {
            graph.get(w[0]).add(w[1]);
            graph.get(w[1]).add(w[0]);
        }
        
        dfs(1, 0);
        return answer;
    }
    
    int dfs(int now, int parent) {
        int size = 1;
        for(int next : graph.get(now)) {
            if(next == parent) continue;
            size += dfs(next, now);
        }
        
        if(parent != 0) {
            answer = Math.min(answer, Math.abs(n - 2 * size));
        }
        return size;
    }
    
}