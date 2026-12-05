import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {
        boolean[] visited = new boolean[dungeons.length];
        return dfs(k, 0, visited, dungeons);
    }
    
    private int dfs(int k, int count, boolean[] visited, int[][] dungeons) {
        int max = count;
        
        for(int i = 0; i < dungeons.length; i++) {
            if(!visited[i] && k >= dungeons[i][0]) {
                visited[i] = true;
                max = Math.max(max, dfs(k - dungeons[i][1], count + 1, visited, dungeons));
                visited[i] = false;
            }
        }
        return max;
    }
}