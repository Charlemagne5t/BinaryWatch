import java.util.*;
class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        Map<Integer, List<String>> map = new HashMap();
        for(int i = 0; i < 6; i++) {
            map.put(i, new ArrayList<>());
        }
        for(int i = 0; i < 60; i++) {
            int c = Integer.bitCount(i);
            if(i > 9) {
                map.get(c).add("" + i);
            }else {
                map.get(c).add("0" + i);
            }
        }
        List<String> res = new ArrayList<>();
        for(int i = 0; i < 12; i++) {
            int c = Integer.bitCount(i);
            int target = turnedOn - c;
            if(target >= 0 && target < 6) {
                List<String> list = map.get(target);
                for(int j = 0; j < list.size(); j++) {
                    res.add(i + ":" + list.get(j));
                }
            }
        }

        return res;
    }
}