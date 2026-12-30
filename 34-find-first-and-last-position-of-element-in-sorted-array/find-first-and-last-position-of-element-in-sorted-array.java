class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = search(nums, target, true); 

        if(first == -1 ) {
            return new int[]{-1,-1};
        }
        int second = search(nums, target, false);
        return new int[]{first,second};
    }

    private int search(int[] nums, int element, boolean isFirst) {
        int low = 0;
        int high = nums.length-1;
        int bound = -1;

        while(low <= high) {
            int mid = low + (high-low)/2;

            if(nums[mid] == element ) {
                bound =  mid ;
                if(isFirst) {
                    high = mid-1;
                } else{
                    low = mid+1;
                }
            } else if( nums[mid]  < element){
                low = mid+1;
            } else {
                high = mid-1;
            } 
        }
        return bound;
    }
    
}