class Solution {
    public boolean hasDuplicate(int[] nums) {
        int size = nums.length;
        Set<Integer> numSet= new HashSet<>();
        for(int num: nums){
            numSet.add(Integer.valueOf(num));
        }
        return numSet.size() != size;
    }
}