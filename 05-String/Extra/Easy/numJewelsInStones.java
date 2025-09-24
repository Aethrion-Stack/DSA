
import java.util.HashMap;
import java.util.HashSet;

class Solution18 {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character,Integer> map = new HashMap<>();

        for (char c : jewels.toCharArray()) {
            map.put(c,map.getOrDefault(c, 0)+1);
            
        }
    }
}