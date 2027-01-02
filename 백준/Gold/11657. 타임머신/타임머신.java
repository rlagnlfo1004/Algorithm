import java.util.*;
import java.io.*;

class Main {
    static final long INF = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        Edge[] edges = new Edge[M];
        long[] distance = new long[N + 1];

        Arrays.fill(distance, INF);
        distance[1] = 0;

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(u, v, w);
        }

        for (int i = 1; i < N; i++) {
            boolean updated = false;

            for (Edge edge : edges) {
                if (distance[edge.u] == INF)  continue;

                long nextDistance = distance[edge.u] + edge.w;
                if (nextDistance < distance[edge.v]) {
                    distance[edge.v] = nextDistance;
                    updated = true;
                }
            }

            if (!updated) break;
        }

        boolean cycle = false;
        for (Edge edge : edges) {
            if (distance[edge.u] == INF) continue;

            if (distance[edge.v] > distance[edge.u] + edge.w) {
                cycle = true;
                break;
            }
        }

        StringBuilder sb = new StringBuilder();
        if (cycle) {
            sb.append("-1\n");
        } else {
            for (int i = 2; i <= N; i++) sb.append(distance[i] == INF ? -1 : distance[i]).append('\n');
        }
        System.out.print(sb);
    }

    static class Edge {
        int u;
        int v;
        int w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }
}
