class Solution {
    public double findMaxAverage(int[] nums, int k) {
           int sum =0;
           for(int i=0; i<k; i++) {
            sum = sum +nums[i];
           } 
           int maxSum = sum ;

           int startIndex = 0 ;
           int lastIndex = k;

           while(lastIndex<nums.length) {
            sum = sum - nums[startIndex];
            sum = sum+nums[lastIndex];

            startIndex++;
            lastIndex++;

            maxSum = Math.max(maxSum,sum);
           }
           return (double) maxSum/k;
        }
    }
