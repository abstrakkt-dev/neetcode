class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;

        Map<Character, Integer> sMap = new HashMap<>();
        for(char c : s.toCharArray()){
            sMap.compute(c, (k,v) -> v == null? 1 : v+1);
        }

        Map<Character, Integer> tMap = new HashMap<>();
         for(char c : t.toCharArray()){
            tMap.compute(c, (k,v) -> v == null? 1 : v+1);
        }

        return sMap.equals(tMap);
    }
}
