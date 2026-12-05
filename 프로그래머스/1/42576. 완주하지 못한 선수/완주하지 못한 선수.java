import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> par = new HashMap<>();
        for(String name : participant) par.put(name, par.getOrDefault(name, 0) + 1);
        
        for(String name : completion) par.put(name, par.get(name) - 1);
        
        for(String name : par.keySet()) {
            if(par.get(name) != 0) return name;
        }
        return "";
    }
}