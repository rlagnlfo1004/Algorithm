/* ========================================================================== */
/*                                                                            */
/*     _   _  ____    _  __ _                                                 */
/*    | | | ||  _ \   | |/ /(_) _ __ ___     Problem : 1948                   */
/*    | |_| || |_) |  | ' / | || '_ ` _ \    Author  : hrkim2001              */
/*    |  _  ||  _ <   | . \ | || | | | | |   Link    : https:// boj.kr/1948    */
/*    |_| |_||_| \_\  |_|\_\|_||_| |_| |_|   Created : 2026/12/29 21:41:44    */
/*                                                                            */
/* ========================================================================== */
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        List<List<Node>> A = new ArrayList<>();
        List<List<Node>> reverseA = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            A.add(new ArrayList<>());
            reverseA.add(new ArrayList<>());
        }

        int[] D = new int[n + 1];
        for(int i = 0; i < m; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            A.get(u).add(new Node(v, w));
            reverseA.get(v).add(new Node(u, w));
            D[v]++;
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        Queue<Integer> Q = new ArrayDeque<>();
        Q.offer(start);
        int[] distance = new int[n + 1];
        while(!Q.isEmpty()) {
            int u = Q.poll();
            for(Node next : A.get(u)) {
                distance[next.v] = Math.max(distance[next.v], distance[u] + next.w);
                if(--D[next.v] == 0) Q.offer(next.v);
            }
        }

        int count = 0;
        boolean[] visited = new boolean[n + 1];
        Q = new ArrayDeque<>();
        Q.offer(end);
        visited[end] = true;
        while(!Q.isEmpty()) {
            int u = Q.poll();
            for(Node next : reverseA.get(u)) {
                if(distance[u] - next.w == distance[next.v]) {
                    count++;
                    if(!visited[next.v]) {
                        Q.offer(next.v);
                        visited[next.v] = true;
                    }
                }
            }
        }
        System.out.println(distance[end]);
        System.out.println(count);
    }

}

class Node {
    int v, w;

    Node(int v, int w) {
        this.v = v;
        this.w = w;
    }
}
