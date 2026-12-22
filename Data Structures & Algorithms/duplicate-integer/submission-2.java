class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int num: nums){
            if(seen.add(num) == false){ // this will return false if set has already that element
                return true;
            }; 
        }
        return false;
    }
}