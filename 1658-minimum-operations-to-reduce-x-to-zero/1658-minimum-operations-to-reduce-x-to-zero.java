class Solution {
    public int minOperations(int[] nums, int x) {
        int max = -1;
        int total = 0;
        for(int i = 0; i< nums.length;i++){
            total+= nums[i];
        }
        if(total < x)return -1;
        int sum = 0;
        int j = 0;
        for(int i = 0; i< nums.length;i++){
            sum+= nums[i];
            while(sum > total - x){
                sum-= nums[j];
                j++;
            }
            if(sum == total - x){
                max = Math.max(max,i - j + 1);
            }
            
        }
        return max != -1 ? nums.length - max : -1;
    }
}