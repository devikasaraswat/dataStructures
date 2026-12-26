class Solution {
    public int majorityElement(int[] nums) {
        int length = nums.length;
        int count = 0;
        int candidate = -1;

        for (int num : nums) {
            if(count == 0 ) {
                candidate = num;
                count ++;
            } else if( num == candidate ) {
                count++;
            } else {
                count --;
            }
        }

        count = 0;
        for (int num : nums) {
            if(candidate == num) {
                count++;
            }
        }

        if(count > length/2) {
            return candidate;
        } else {
            return -1;
        }

    }
}