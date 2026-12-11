class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // idea: permuations
        HashMap<String,List<String>> map = new HashMap<String,List<String>>();
        // dict-order element 
        
        for(int i=0;i<strs.length;i++){
            String dictedStr = strs[i].chars().sorted().mapToObj(c->String.valueOf((char)c)).collect(Collectors.joining());
            
            if(!map.containsKey(dictedStr)){
                ArrayList list = new ArrayList();
                list.add(strs[i]);
                map.put(dictedStr,list);
            }
            else{
                map.get(dictedStr).add(strs[i]);
            }
        }
        return new ArrayList(map.values());
        
    }
}
