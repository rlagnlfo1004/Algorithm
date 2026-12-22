import java.io.*;
import java.util.*;

class Main {

    static int[] max = new int[3];
    static boolean[][] visited = new boolean[201][201];
    static int[] sender = { 0, 0, 1, 1, 2, 2 };
    static int[] receiver = { 1, 2, 0, 2, 0, 1 };
    static Set<Integer> answer = new TreeSet<>();

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        max[0] = sc.nextInt();
        max[1] = sc.nextInt();
        max[2] = sc.nextInt();

        BFS();
        for(int ans : answer) System.out.print(ans + " ");
    }

    private static void BFS() {
        visited[0][0] = true;
        answer.add(max[2]);

        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(new Node(0 ,0));
        
        while(!queue.isEmpty()) {
            Node now = queue.poll();
            int A = now.A;
            int B = now.B;
            int C = max[2] - A - B;

            for(int i = 0; i < 6; i++) {
                int[] next = new int[]{ A, B, C };
                next[receiver[i]] += next[sender[i]];
                next[sender[i]] = 0;

                if(next[receiver[i]] > max[receiver[i]]) {
                    next[sender[i]] += next[receiver[i]] - max[receiver[i]];
                    next[receiver[i]] = max[receiver[i]];
                }

                if(!visited[next[0]][next[1]]) {
                    if(next[0] == 0) answer.add(next[2]);
                    queue.add(new Node(next[0], next[1]));
                    visited[next[0]][next[1]] = true;
                }
            }
        }

    }
}

class Node {
    int A;
    int B;
    
    public Node (int a, int b) {
        A = a;
        B = b;
    }
}