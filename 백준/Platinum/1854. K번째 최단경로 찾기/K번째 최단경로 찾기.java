import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[][] cost = new int[n + 1][n + 1];
        PriorityQueue<Integer>[] dist = new PriorityQueue[n + 1];
        for (int i = 0; i <= n; i++) dist[i] = new PriorityQueue<>(Collections.reverseOrder());
        dist[1].offer(0);

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            cost[u][v] = w;
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{1, 0});

        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int u = now[0], d = now[1];

            for (int v = 1; v <= n; v++) {
                if (cost[u][v] == 0) continue;
                int nd = d + cost[u][v];

                if (dist[v].size() < k) {
                    dist[v].offer(nd);
                    pq.offer(new int[]{v, nd});
                } else if (dist[v].peek() > nd) {
                    dist[v].poll();
                    dist[v].offer(nd);
                    pq.offer(new int[]{v, nd});
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(dist[i].size() < k ? -1 : dist[i].peek()).append('\n');
        }
        System.out.print(sb);
    }
}
