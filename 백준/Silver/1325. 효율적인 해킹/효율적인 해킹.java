import java.io.*;
import java.util.*;

class Main {

    static boolean[] visited;
    static int[] count;
    static int N, M;
    static ArrayList<Integer>[] A;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        count = new int[N + 1];
        visited = new boolean[N + 1];
        A = new ArrayList[N + 1];
        
        for(int i = 0; i <= N; i++) {
            A[i] = new ArrayList<>();
        }

        for(int i = 0; i < M; i++) {
            st =  new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            A[a].add(b);
        }

        for(int i = 1; i <= N; i++) {
            Arrays.fill(visited, false);
            BFS(i);
        }


        int max = 0;
        for(int i = 1; i <= N; i++) {
            max = Math.max(count[i], max);
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= N; i++) {
            if(count[i] == max) sb.append(i).append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    public static void BFS(int index) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(index);
        visited[index] = true;

        while(!queue.isEmpty()) {
            int now = queue.poll();
            for(int next : A[now]) {
                if(!visited[next]) {
                    visited[next] = true;
                    count[next]++;
                    queue.add(next);
                }
            }
        }

    }
}