import java.util.*;
import java.io.*;

class Main {

    static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        parent = new int[N + 1];
        for(int i = 1; i <= N; i++) parent[i] = i;

        for(int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = 1; j <= N; j++) {
                if(st.nextToken().equals("1") && j > i) union(i, j);
            }
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        int root = find(Integer.parseInt(st.nextToken()));
        boolean answer = true;
        for(int i = 1; i < M; i++) {
            if(root != find(Integer.parseInt(st.nextToken()))) {
                answer = false;
                break;
            }
        }

        System.out.println(answer ? "YES" : "NO");
    }

    private static int find(int a) {
        if(a == parent[a]) return a;
        return parent[a] = find(parent[a]);
    }

    private static void union(int a, int b) {
        a = find(a);
        b = find(b);
        if(a != b) parent[b] = a;
    }
}