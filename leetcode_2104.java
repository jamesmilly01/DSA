class Solution {
    public long subArrayRanges(int[] nums) {
        // maine two pointer approach ke baare me socha hai. har point of time pe mai smallest and largest check karta rahunga. 
        // kind off nsquare time complexity ayegi. 

        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        long sum = 0;
        for(int i =0;i<n;i++){
            min = nums[i];
            max = nums[i];
            for(int j=i;j<n;j++){
                // now for every j we will check whether its smallest or largest.
                min = Math.min(min , nums[j]);
                max = Math.max(max , nums[j]);
                sum += (long) max - min;
            }
        }
        return sum;
    }
}