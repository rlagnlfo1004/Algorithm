import java.io.*;
import java.util.*;

class Main {

    static List<Integer>[] A;
    static boolean[] visited;
    static int[] check;
    static boolean result;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        for(int t = 0; t < T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int V = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());

            A = new ArrayList[V + 1];
            for(int i = 1; i <= V; i++) A[i] = new ArrayList<>();
            visited = new boolean[V + 1];
            check = new int[V + 1];

            for(int i = 0; i < E; i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                A[u].add(v);
                A[v].add(u);
            }

            result = true;
            for(int i = 1; i <= V; i++) {
                if(!result) break;

                if (!visited[i]) DFS(i);
                else continue;
            }

            if(result) System.out.println("YES");
            else System.out.println("NO");
        }
    }

    private static void DFS(int node) {
        visited[node] = true;

        for(int i : A[node]) {
            if(!visited[i]) {
                check[i] = (check[node] + 1) % 2;
                DFS(i);
            } else if(check[i] == check[node]) {
                result = false;
                return;
            }
        }
    }

}