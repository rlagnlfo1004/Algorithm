/* ========================================================================== */
/*                                                                            */
/*     _   _  ____    _  __ _                                                 */
/*    | | | ||  _ \   | |/ /(_) _ __ ___     Problem : 1516                   */
/*    | |_| || |_) |  | ' / | || '_ ` _ \    Author  : hrkim2001              */
/*    |  _  ||  _ <   | . \ | || | | | | |   Link    : https://boj.kr/1516    */
/*    |_| |_||_| \_\  |_|\_\|_||_| |_| |_|   Created : 2026/12/29 15:10:51    */
/*                                                                            */
/* ========================================================================== */
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        List<List<Integer>> A = new ArrayList<>();
        for(int i = 0; i <= N; i++) A.add(new ArrayList<>());
        int[] D = new int[N + 1];
        int[] T = new int[N + 1];

        for(int e = 1; e <= N; e++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            T[e] = Integer.parseInt(st.nextToken());
            int s;
            while((s = Integer.parseInt(st.nextToken())) != -1) {
                D[e]++;
                A.get(s).add(e);
            }
        }

        Queue<Integer> Q = new ArrayDeque<>();
        int[] answer = new int[N + 1];
        for(int i = 1; i <= N; i++) {
            if(D[i] == 0) {
                Q.offer(i);
                answer[i] = T[i];
            }
        }

        while(!Q.isEmpty()) {
            int now = Q.poll();
            for(int next : A.get(now)) {
                answer[next] = Math.max(answer[next], answer[now] + T[next]);
                if(--D[next] == 0) Q.offer(next);
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= N; i++) sb.append(answer[i]).append("\n");
        System.out.print(sb.toString());
    }
}