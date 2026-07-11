import java.util.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        
        ArrayList<Edge>[] A = new ArrayList[N + 1];
        for(int i = 1; i <= N; i++) A[i] = new ArrayList<>();
        for(int[] r : road) {
            int a = r[0];
            int b = r[1];
            int c = r[2];
            
            A[a].add(new Edge(b, c));
            A[b].add(new Edge(a, c));
        }
        
        int[] distance = new int[N + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[1] = 0;
        
        PriorityQueue<Edge> Q = new PriorityQueue<>();
        Q.add(new Edge(1, 0));
        
        while(!Q.isEmpty()) {
            Edge now = Q.poll();
            if(now.c > K || now.c > distance[now.b]) continue;
            
            for(Edge next : A[now.b]) {
                int dist = now.c + next.c;
                if(dist < distance[next.b]) {
                    distance[next.b] = dist;
                    Q.add(new Edge(next.b, dist));
                }
            }
        }
        
        int answer = 0;
        for(int i = 1; i <= N; i++) {
            if(distance[i] <= K) answer++;
        }
        return answer;
    }
    
    class Edge implements Comparable<Edge> {
        int b;
        int c;
        
        Edge(int b, int c) {
            this.b = b;
            this.c = c;
        }
        
        public int compareTo(Edge e) {
            return this.c - e.c;
        }
    }
}