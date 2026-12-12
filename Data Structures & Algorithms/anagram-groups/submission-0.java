class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {
            char[] x = strs[i].toCharArray();
            Arrays.sort(x);
            String st = new String(x);
            map.computeIfAbsent(st, k -> new ArrayList<>()).add(i);
        }
        for(Map.Entry<String, List<Integer>> e : map.entrySet()){
            List<Integer> idx = e.getValue();
            List<String> temp = new ArrayList<>();
            for(int id : idx){
                temp.add(strs[id]);
            }
            res.add(temp);
        }

        return res;
    }
}
