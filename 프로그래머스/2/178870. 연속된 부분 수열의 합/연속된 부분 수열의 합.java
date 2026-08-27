class Solution {
    public int[] solution(int[] sequence, int k) {
        int n = sequence.length;
        int sum = sequence[0];
        int s = 0, e = 0;
        int bestLen = Integer.MAX_VALUE;
        int[] answer = new int[2];
        
        while (s <= e && e < n) {
            if (sum < k) {
                e++;
                if (e < n) sum += sequence[e];
                else break;
            } else if (sum > k) {
                sum -= sequence[s];
                s++;
                if(s > e) {
                    e = s;
                    if (e < n) sum += sequence[e];
                }
            } else {
                int len = e - s;
                if(len < bestLen) {
                    answer[0] = s;
                    answer[1] = e;
                    bestLen = len;
                }
                
                sum -= sequence[s];
                s++;
                if (s > e) {
                    e = s;
                    if (e < n) sum += sequence[e];
                }
            }
        }
        
        return answer;
    }
}