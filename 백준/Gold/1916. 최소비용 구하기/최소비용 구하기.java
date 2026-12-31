/* ============================================================================================ */
/*                                                                                              */
/*     _   _  ____    _  __ _                                                                   */
/*    | | | ||  _ \   | |/ /(_) _ __ ___     Problem : 1916                                     */
/*    | |_| || |_) |  | ' / | || '_ ` _ \    Author  : hrkim2001                                */
/*    |  _  ||  _ <   | . \ | || | | | | |   Link    : https://www.acmicpc.net/problem/1916     */
/*    |_| |_||_| \_\  |_|\_\|_||_| |_| |_|   Created : 2026/12/31 21:59:23                      */
/*                                                                                              */
/* ============================================================================================ */
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        
        List<List<Edge>> A = new ArrayList<>();
        for(int i = 0; i <= N; i++) A.add(new ArrayList<>());

        int[] dist = new int[N + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        boolean[] visited = new boolean[N + 1];

        for(int i = 0; i < M; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            A.get(u).add(new Edge(v, w));
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        dist[s] = 0;
        PriorityQueue<int[]> Q = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        Q.offer(new int[]{ s, 0 });

        while(!Q.isEmpty()) {
            int[] cur = Q.poll();
            if(cur[0] == e) {
                System.out.println(cur[1]);
                return;
            }

            if(visited[cur[0]]) continue;
            visited[cur[0]] = true;

            for(Edge next : A.get(cur[0])) {
                if(visited[next.v]) continue;
                if(dist[next.v] > dist[cur[0]] + next.w) {
                    dist[next.v] = dist[cur[0]] + next.w;
                    Q.offer(new int[] { next.v, dist[next.v]} );
                }
            }
        }
    }

    static class Edge {
        int v, w;
        Edge(int v, int w) {
            this.v = v;
            this.w = w;
        }
    }
}
