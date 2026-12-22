import java.util.*;

class Main {
    static int[] max;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        max = new int[]{ sc.nextInt(), sc.nextInt(), sc.nextInt() };

        boolean[] answer = bfs();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i <= max[2]; i++) {
            if(answer[i]) sb.append(i).append(' ');
        }
        System.out.println(sb.toString());
    }

    private static boolean[] bfs() {
        boolean[][] visited = new boolean[201][201];
        boolean[] answer = new boolean[201];
        Queue<int[]> queue = new ArrayDeque<>();

        visited[0][0] = true;
        answer[max[2]] = true;
        queue.offer(new int[] { 0, 0, max[2] });

        int[] send = new int[] { 0, 0, 1, 1, 2, 2 };
        int[] receive = new int[] { 1, 2, 0, 2, 0, 1 };

        while(!queue.isEmpty()) {
            int[] now = queue.poll();
            if(now[0] == 0) answer[now[2]] = true;

            for(int i = 0; i < 6; i++) {
                int r = receive[i];
                int s = send[i];

                int[] next = now.clone();
                int amount = Math.min(max[r] - now[r], now[s]);
                next[r] += amount;
                next[s] -= amount;

                if(visited[next[0]][next[1]]) continue;
                visited[next[0]][next[1]] = true;
                queue.offer(new int[] { next[0], next[1], next[2]});
            }
        }
        return answer;
    }
}
