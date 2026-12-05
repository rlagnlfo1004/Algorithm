import java.util.*;

class Solution {
    public boolean solution(String[] phone_book) {
        Set<String> set = new HashSet<>(Arrays.asList(phone_book));
        for(String num : phone_book) {
            for(int i = 1; i < num.length(); i++) {
                if(set.contains(num.substring(0, i))) return false;
            }
        }
        return true;
    }
}

// import java.util.Arrays;

// class Solution {
//     public boolean solution(String[] phone_book) {
//         Arrays.sort(phone_book);
//         for(int i = 1; i < phone_book.length; i++) {
//             if(phone_book[i].startsWith(phone_book[i - 1])) {
//                 return false;
//             }
//         }
//         return true;
//     }
// }