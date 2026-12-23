class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> lookUp= new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int num = nums[i];
            int checkNum = target - num;
            int[] ans = new int[]{0,0};
            if(lookUp.containsKey(checkNum)){
                int complementIndex = lookUp.get(checkNum);
                if(i < complementIndex){
                    ans[0] = i;
                    ans[1] = complementIndex;
                }else{
                    ans[0] = complementIndex;
                    ans[1] = i;
                }
                return ans;  
            }
            lookUp.put(num,i);
        }
        return new int[]{-1,-1};
    }
}
