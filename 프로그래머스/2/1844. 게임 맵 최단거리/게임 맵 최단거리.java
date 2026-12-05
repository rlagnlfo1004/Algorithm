import java.util.*;

class Solution {
    int n;
    int m;
    int[] dx = new int[]{-1, 0, 0, 1};
    int[] dy = new int[]{0, 1, -1, 0};
    
    public int solution(int[][] maps) {
        n = maps.length;
        m = maps[0].length;
        
        return BFS(maps);
    }
    
    private int BFS(int[][] maps) {
        int[][] visited = new int[n][m];
        visited[0][0] = 1;
        
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{0, 0});
        
        while(!queue.isEmpty()) {
            int[] now = queue.poll();
            int x1 = now[0];
            int y1 = now[1];
            int w1 = visited[x1][y1];
            
            for(int i = 0; i < 4; i++) {
                int x2 = x1 + dx[i];
                int y2 = y1 + dy[i];
                
                if(x2 >= 0 && x2 < n && y2 >= 0 && y2 < m
                   && maps[x2][y2] == 1 && visited[x2][y2] == 0) {
                    
                    if(x2 == n - 1 && y2 == m - 1) return w1 + 1;
                    
                    visited[x2][y2] = w1 + 1;
                    queue.add(new int[]{x2, y2});
                }
            }
        }
        return -1;
    }
    
}