class Solution {
    int[] parent;
    
    public int solution(int n, int[][] wires) {
        int answer = n;
        
        for(int t = 0; t < wires.length; t++) {
            // 1. parent 초기화
            parent = new int[n + 1];
            for(int i = 1; i <= n; i++) parent[i] = i;
            
            // 2. t 번째 간선만 제외하고 전부 union
            for(int i = 0; i < wires.length; i++) {
                if(i == t) continue;
                union(wires[i][0], wires[i][1]);
            }
            
            // 3. 1번 노드와 같은 그룹인 노드 수 세기
            int root = find(1), count = 0;
            for(int x = 1; x <= n; x++) {
                if(find(x) == root) count++;
            }
            answer = Math.min(answer, Math.abs(n - 2 * count));
        }
        return answer;
    }
    
    int find(int x) {
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }
    
    void union(int a, int b) {
        a = find(a);
        b = find(b);
        if(a != b) parent[b] = a;
    }
}