import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());

        for(int test = 0; test < T; test++) {
            int answer = 0;

            br.readLine();
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] A = new int[N];
            long sumA = 0;
            long sumB = 0;

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < N; i++) {
                int num = Integer.parseInt(st.nextToken());
                A[i] = num;
                sumA += num;
            }

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < M; i++) {
                sumB += Integer.parseInt(st.nextToken());
            }

            double avgA = (double) sumA / N;
            double avgB = (double) sumB / M;

            for(int i = 0; i < N; i++) {
                if(avgA > A[i] && avgB < A[i]) answer++;
            }

            bw.write(answer + "\n");
        }

        bw.flush();
    }
}