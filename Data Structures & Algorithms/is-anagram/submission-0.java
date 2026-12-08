class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map1 = new HashMap<Character,Integer>();
        HashMap<Character,Integer> map2 = new HashMap<Character,Integer>();
        for(char c:s.toCharArray()){
            if(!map1.containsKey(c))
                map1.put(c,0);
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        for(char c:t.toCharArray()){
            if(!map2.containsKey(c))
                map2.put(c,0);
            map2.put(c,map2.getOrDefault(c,0)+1);
        }
        return map1.equals(map2);

    }
}
