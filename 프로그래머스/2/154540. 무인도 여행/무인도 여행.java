import java.util.*;

class Solution {
    
    int n, m;
    boolean[][] visited;
    int[] dx = new int[]{-1, 0, 0, 1};
    int[] dy = new int[]{0, 1, -1, 0};
    
    public int[] solution(String[] maps) {
        n = maps.length;
        m = maps[0].length();
        visited = new boolean[n][m];
        
        List<Integer> answer = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!visited[i][j] && maps[i].charAt(j) != 'X') {
                    answer.add(BFS(i, j, maps));
                }
            }
        }
        if(answer.isEmpty()) return new int[]{-1};
        Collections.sort(answer);
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
    
    private int BFS(int a, int b, String[] maps) {
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{a, b});
        visited[a][b] = true;
        int sum = maps[a].charAt(b) - '0';
        
        while(!q.isEmpty()) {
            int[] now = q.poll();
            for(int i = 0; i < 4; i++) {
                int x = now[0] + dx[i];
                int y = now[1] + dy[i];
                
                if(x >= 0 && x < n && y >= 0 && y < m && !visited[x][y] && maps[x].charAt(y) != 'X') {
                    q.add(new int[]{x, y});
                    visited[x][y] = true;
                    sum += maps[x].charAt(y) - '0';
                }
            }
        }
        return sum;
    }
}