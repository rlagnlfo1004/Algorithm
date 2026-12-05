// import java.util.*;

// class Solution {
//     public int solution(String[][] clothes) {
//         Map<String, Set<String>> map = new HashMap<>();
        
//         for(String c[] : clothes) {
//             String name = c[0];
//             String type = c[1];
            
//             map.putIfAbsent(type, new HashSet<>());
//             map.get(type).add(name);
//         }

//         int answer = 1;
//         for(Set<String> set : map.values()) {
//             answer *= set.size() + 1;
//         }
        
//         return answer - 1;
//     }
// }


import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        Map<String, Set<String>> map = new HashMap<>();
        for(String[] cloth : clothes) {
            String c = cloth[0];
            String t = cloth[1];
            
            map.putIfAbsent(t, new HashSet<>());
            map.get(t).add(c);
        }
        
        int answer = 1;
        for(Set<String> set : map.values()) {
            answer *= set.size() + 1;
        }
        return answer - 1;
    }
}