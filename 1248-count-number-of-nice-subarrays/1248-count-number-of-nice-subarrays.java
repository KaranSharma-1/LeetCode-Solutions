class Solution {
    int atMost(int[]nums,int k){
        int count = 0;
        int ans = 0;
        int j = 0;
        for(int i = 0; i <nums.length;i++){
            if(nums[i]%2!=0){
                count++;
            }
            while(count > k){
                if(nums[j]%2!=0){
                count--;
            }
            j++;
            }
                ans+= i - j + 1;
        }
        return ans;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k - 1);
    }
}