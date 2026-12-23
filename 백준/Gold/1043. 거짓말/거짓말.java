import java.util.*;
import java.io.*;

class Main {

    static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        parent = new int[N + 1];
        for(int i = 0; i <= N; i++) parent[i] = i;

        st = new StringTokenizer(br.readLine());
        int c = Integer.parseInt(st.nextToken());
        for(int i = 0; i < c; i++) {
            union(0, Integer.parseInt(st.nextToken()));
        }

        int[] A = new int[M];
        for(int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            c = Integer.parseInt(st.nextToken());
            A[i] = Integer.parseInt(st.nextToken());
            for(int j = 1; j < c; j++) {
                union(A[i], Integer.parseInt(st.nextToken()));
            }
        }

        int answer = 0;
        for(int i = 0; i < M; i++) {
            if(find(A[i]) != find(0)) answer++;
        }
        System.out.println(answer);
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