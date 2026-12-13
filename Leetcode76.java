import java.util.HashMap;

public class Leetcode76 {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) {
            return "";
        }

        HashMap<Character,Integer> mapS = new HashMap<>();
        HashMap<Character,Integer> mapT = new HashMap<>();

        for(int i = 0; i < t.length(); i++) {
            char cur = t.charAt(i);
            mapT.put(cur, mapT.getOrDefault(cur, 0) + 1);
        }

        int l = 0;

        while(l < s.length()) {
            char lc = s.charAt(l);
            if(mapT.containsKey(lc)) {
                break;
            } else {
                l++;
            }
        }

        if(l >= s.length()) {
            return "";
        }

        int r = l;
        int formed = 0;
        int min = Integer.MAX_VALUE;
        int lr = -1;
        int rr = -1;

        while (l <= r && r < s.length()) {
            //expand
            char cur = s.charAt(r);
            if(!mapT.containsKey(cur)) {
                r++;
                continue;   
            }

            mapS.put(cur, mapS.getOrDefault(cur,0) + 1);

            if(mapS.get(cur).equals(mapT.get(cur))) {
                formed++;
            }

            if(formed == mapT.size()) {
                //shrink
                while(l < r) {
                    char c = s.charAt(l);
                    if(!mapS.containsKey(c) || mapS.get(c) > mapT.get(c)) {
                        if(mapS.containsKey(c)){mapS.put(c, mapS.get(c) - 1);}
                        l++;
                    } else {
                        break;
                    }
                }
                if(min > r - l + 1) {
                    min = r - l + 1;
                    lr = l;
                    rr = r;
                }
                char c2 = s.charAt(l);
                mapS.put(c2, mapS.get(c2) - 1);
                if(mapS.get(c2) == 0) {
                    mapS.remove(c2);
                }
                formed--;
                l++;
            }

            r++;
        }
        if(lr == -1) {
            return "";
        }

        return s.substring(lr,rr+1);
    }
}