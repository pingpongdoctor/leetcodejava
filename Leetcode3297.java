import java.util.HashMap;

public class Leetcode3297 {
    public long validSubstringCount(String word1, String word2) {
        if(word1.length() < word2.length()) {
            return 0;
        }
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(char w : word2.toCharArray()) {
            map2.put(w, map2.getOrDefault(w,0) + 1);
        }
        HashMap<Character,Integer> map1 = new HashMap<>();
        int formed = 0;
        int l = 0;
        int r = 0;
        long count = 0;

        while(l <= r && r < word1.length()) {
            char cur = word1.charAt(r);

            if(!map2.containsKey(cur)) {
                r++;
                continue;
            }

            map1.put(cur, map1.getOrDefault(cur, 0) + 1);
            if(map1.get(cur).equals(map2.get(cur))) {
                formed++;
            }

            while(formed == map2.size()) {
                count += word1.length() - r;
                char leave = word1.charAt(l);
                l++;

                if(map1.containsKey(leave)) {
                    map1.put(leave, map1.get(leave) - 1);
                    if((map1.get(leave) < map2.get(leave))) {
                        formed--;
                    }
                    
                    if(map1.get(leave) == 0) {
                        map1.remove(leave);
                    }
                }
            }

            r++;
        }

        return count;
    }
}