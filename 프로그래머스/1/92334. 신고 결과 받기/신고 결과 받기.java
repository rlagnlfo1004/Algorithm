import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        Map<String, Integer> idx = new HashMap<>();
        for(int i = 0; i < id_list.length; i++) idx.put(id_list[i], i);
        
        Set<String> unique = new HashSet<>(Arrays.asList(report));
        
        int[] reported = new int[id_list.length];
        for (String str : unique) {
            String target = str.split(" ")[1];
            reported[idx.get(target)]++;
        }
        
        int[] answer = new int[id_list.length];
        for (String str : unique) {
            String[] p = str.split(" ");
            if(reported[idx.get(p[1])] >= k) answer[idx.get(p[0])]++;
        }
        return answer;
    }
}