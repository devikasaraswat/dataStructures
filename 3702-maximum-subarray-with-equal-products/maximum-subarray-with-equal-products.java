class Solution {
    public int maxLength(int[] nums) {
        
        int length = nums.length;
        int maxLength = 0;

        for(int i = 0 ; i< length ; i++) {
             int lcmArr= 1;
             int gcdArr =0;
             int maxProduct = 1;

             for(int j = i ; j<length ; j++) {
                    maxProduct = maxProduct * nums[j] ;
                    gcdArr = calculateGcd (gcdArr, nums[j] );
                    lcmArr =  calculateLcm(lcmArr, nums[j]);

                    if(maxProduct == gcdArr * lcmArr) {
                        maxLength = Math.max(maxLength, j-i+1);
                    }
             }
        }
        return maxLength;

    }

    private int calculateGcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

      private int calculateLcm(int a, int b) {
        return a / calculateGcd(a, b) * b;
      }
    
    
}