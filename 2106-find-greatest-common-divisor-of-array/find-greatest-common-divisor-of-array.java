class Solution {
    public int findGCD(int[] nums) {
       final int min = Arrays.stream(nums).min().getAsInt();
        final int max = Arrays.stream(nums).max().getAsInt();
        return gcd(min, max);
    }

    int gcd(int a, int b ) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}