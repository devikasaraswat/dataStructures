class Solution {
    public boolean isGood(int[] nums) {
        
        int length = nums.length;
        int maxValue = nums[0];

        for (int counter = 0;counter<length; counter++)  {
            maxValue = Math.max(maxValue,nums[counter]);
        }

        if(length != maxValue+1) {
             return false;
        }

        int[] frequency = new int[maxValue+1];
        for(int num: nums) { 
            if(num < 1) {
                return false;
            } else {
                frequency[num]++;
            }
        }

        for(int i =1; i< maxValue; i++) {
            if(frequency[i] != 1) {
                return false;
            }
        }
        return frequency[maxValue] == 2;
    }
}