class Solution {
    public int[] twoSum(int[] nums, int target) {
        var prevMap = new HashMap<Integer,Integer>();

        for (int i = 0; i < nums.length; i++){
            int goal = target - nums[i];
            if (prevMap.containsKey(goal))
                return new int[]{prevMap.get(goal),i};
            prevMap.put(nums[i],i);
        }

        return new int[] {};
    }
}
