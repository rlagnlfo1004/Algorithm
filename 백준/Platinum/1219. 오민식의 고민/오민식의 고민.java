/* ============================================================================================ */
/*                                                                                              */
/*     _   _  ____    _  __ _                                                                   */
/*    | | | ||  _ \   | |/ /(_) _ __ ___     Problem : 1219                                     */
/*    | |_| || |_) |  | ' / | || '_ ` _ \    Author  : hrkim2001                                */
/*    |  _  ||  _ <   | . \ | || | | | | |   Link    : https://www.acmicpc.net/problem/1219     */
/*    |_| |_||_| \_\  |_|\_\|_||_| |_| |_|   Created : 2027/01/02 14:31:10                      */
/*                                                                                              */
/* ============================================================================================ */
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        long[] distance = new long[N];
        int[] earn = new int[N];
        Edge[] edges = new Edge[M];

        for(int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(u, v, w);
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++) earn[i] = Integer.parseInt(st.nextToken());

        Arrays.fill(distance, Long.MIN_VALUE);
        distance[s] = earn[s];

        for(int i = 0; i < N * 2; i++) {
            for(Edge edge : edges) {
                if(distance[edge.u] == Long.MIN_VALUE) continue;
                
                else if(distance[edge.u] == Long.MAX_VALUE) distance[edge.v] = Long.MAX_VALUE;

                else if(distance[edge.v] < distance[edge.u] - edge.w + earn[edge.v]) {
                    distance[edge.v] = distance[edge.u] - edge.w + earn[edge.v];
                    if(i > N - 2) distance[edge.v] = Long.MAX_VALUE;
                }
            }
        }

        if(distance[e] == Long.MAX_VALUE) System.out.println("Gee");
        else if (distance[e] == Long.MIN_VALUE) System.out.println("gg");
        else System.out.println(distance[e]);
    }

    static class Edge {
        int u, v, w;
        Edge (int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }
}
