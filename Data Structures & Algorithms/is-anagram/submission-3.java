class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        HashMap<Character,Integer> nap=new HashMap<>();
        for(char i:s.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(char i:t.toCharArray()){
            nap.put(i,nap.getOrDefault(i,0)+1);
        }
        if(map.size()!=nap.size()) return false;
        for(char i:map.keySet()){
            if(!nap.containsKey(i)) return false;
            if(!map.get(i).equals(nap.get(i))) return false;
        }
        return true;

    }
}
