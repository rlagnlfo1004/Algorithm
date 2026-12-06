import java.util.*;

class Solution {
    
    int n, m;
    char[][] grid;
    boolean[][] visited;
    int[] dx = {-1, 0, 0, 1};
    int[] dy = {0, 1, -1, 0};
    
    public int[] solution(String[] maps) {
        n = maps.length;
        m = maps[0].length();
        grid = new char[n][m];
        
        for(int i = 0; i < n; i++) grid[i] = maps[i].toCharArray();
        visited = new boolean[n][m];

        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (!visited[i][j] && grid[i][j] != 'X')
                    answer.add(bfs(i, j));

        if (answer.isEmpty()) return new int[]{-1};
        Collections.sort(answer);
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }

    private int bfs(int a, int b) {
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{a, b});
        visited[a][b] = true;
        int sum = grid[a][b] - '0';
        
        while(!q.isEmpty()) {
            int[] now = q.poll();
            for(int d = 0; d < 4; d++) {
                int x = now[0] + dx[d], y = now[1] + dy[d];
                
                if(x < 0 || x >= n || y < 0 || y >= m) continue;
                if(visited[x][y] || grid[x][y] == 'X') continue;
                
                visited[x][y] = true;
                sum += grid[x][y] - '0';
                q.add(new int[]{x, y});
            }
        }
        return sum;
    }
}