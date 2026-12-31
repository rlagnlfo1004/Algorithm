import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(br.readLine());

        List<List<Edge>> A = new ArrayList<>();
        for (int i = 0; i <= V; i++) A.add(new ArrayList<>());

        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            A.get(u).add(new Edge(v, w));
        }

        int[] dist = new int[V + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        boolean[] visited = new boolean[V + 1];

        PriorityQueue<Edge> Q = new PriorityQueue<>();
        dist[S] = 0;
        Q.offer(new Edge(S, 0));

        while (!Q.isEmpty()) {
            Edge cur = Q.poll();
            int now = cur.to;
            if (visited[now]) continue;
            visited[now] = true;

            for (Edge edge : A.get(now)) {
                int weight = dist[now] + edge.weight;

                if (!visited[edge.to] && weight < dist[edge.to]) {
                    dist[edge.to] = weight;
                    Q.offer(new Edge(edge.to, weight));
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= V; i++) {
            sb.append(dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]).append('\n');
        }
        System.out.print(sb);
    }

    static class Edge implements Comparable<Edge> {
        int to, weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge e) {
            return Integer.compare(this.weight, e.weight);
        }
    }
}
