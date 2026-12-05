import java.util.*;

class Solution {
    
    public int[] solution(String today, String[] terms, String[] privacies) {
        // 약관 -> 달 수 
        Map<String, Integer> term = new HashMap<>();
        for(String t : terms) {
            String[] p = t.split(" ");
            term.put(p[0], Integer.parseInt(p[1]));
        }
     
        int todayDays = toDays(today);
        
        List<Integer> answer = new ArrayList<>();
        for(int i = 0; i < privacies.length; i++) {
            String[] p = privacies[i].split(" ");
            int expire = toDays(p[0]) + term.get(p[1]) * 28;
            if(todayDays >= expire) answer.add(i + 1);
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
    
    // yyyy.mm.dd -> 일수
    private int toDays(String date) {
        StringTokenizer st = new StringTokenizer(date, ".");
        return Integer.parseInt(st.nextToken()) * 12 * 28
            + Integer.parseInt(st.nextToken()) * 28
            + Integer.parseInt(st.nextToken());
    }
    
}