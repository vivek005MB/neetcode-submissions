class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> lookUp= new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int num = nums[i];
            int checkNum = target - num;
            Integer complementIndex = lookUp.get(checkNum);
            if(complementIndex != null){
                return new int[]{complementIndex, i};
            }
            lookUp.put(num,i);
        }
        return new int[]{};
    }
}
