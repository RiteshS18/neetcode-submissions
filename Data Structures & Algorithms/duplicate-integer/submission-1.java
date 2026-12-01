class Solution {
    public boolean hasDuplicate(int[] nums) {
        //optimised code
        HashSet<Integer> set=new HashSet<>();
        for(int i:nums) set.add(i);
        return set.size()!=nums.length;
    }
}