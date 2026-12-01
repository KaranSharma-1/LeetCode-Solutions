class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = Double.NEGATIVE_INFINITY;
        double sum = 0;
        int j = 0;
        for(int i = 0; i< nums.length;i++){
            sum+= nums[i];
            while(i - j + 1 > k){
                sum-= nums[j];
                j++;
            }
            if(i - j + 1 == k){
                max = Math.max((double) sum/k,max);
            }
            
        }
        return max;
    }
}