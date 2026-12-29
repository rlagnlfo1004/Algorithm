import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<List<Integer>> A = new ArrayList<>();
        for(int i = 0; i <= N; i++) A.add(new ArrayList<>());
        int[] D = new int[N + 1];

        for(int m = 0; m < M; m++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            A.get(a).add(b);
            D[b]++;
        }

        Queue<Integer> Q = new ArrayDeque<>();
        for(int i = 1; i <= N; i++) {
            if(D[i] == 0) Q.offer(i);
        }

        while(!Q.isEmpty()) {
            int now = Q.poll();
            bw.write(now + " ");
            for(int next : A.get(now)) {
                if(--D[next] == 0) Q.add(next);
            }
        }
        bw.flush();
        bw.close();
        br.close();
    }
}