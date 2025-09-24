import java.util.HashMap;

class Solution18 {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character,Integer> map = new HashMap<>();
        int stoneCount = 0;

        if (jewels == null || jewels.isEmpty()) {
            return 0;
        }

        for (char c : stones.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : jewels.toCharArray()) {
            if (map.containsKey(c)) {
                stoneCount += map.get(c);
            }
        }

        return stoneCount;
    }
}
