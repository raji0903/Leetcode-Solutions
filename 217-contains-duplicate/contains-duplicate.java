class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer>set = new HashSet<>();
        boolean found = false;
        for(int num:nums){
            if(!set.add(num)){
                found = true;
                break;
            }
        }
        return found;
        
        
    }
}