class Solution {
    public int solution(String s) {
        int n = s.length();
        int answer = n;
        
        for(int unit = 1; unit <= n / 2; unit++) {
            String prev = s.substring(0, unit);
            int count = 1;
            int len = 0;
            
            for(int i = unit; i < n; i += unit) {
                String cur = s.substring(i, Math.min(i + unit, n));
                
                if(prev.equals(cur)) {
                    count++;
                } else {
                    len += (count > 1 ? String.valueOf(count).length() : 0) 
                        + prev.length();
                    prev = cur;
                    count = 1;
                }
            }
            len += (count > 1 ? String.valueOf(count).length() : 0) + prev.length();
            answer = Math.min(len, answer);
        }
        return answer;
    }
}