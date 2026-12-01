class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        if(k > nums.length)return 0;
    int j = 0;
    long max = 0;
    long sum = 0;
    HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i< nums.length;i++){
            while (set.contains(nums[i]) || (i - j + 1) > k){
                sum-= nums[j];
                set.remove(nums[j]);
                j++;
            }
            set.add(nums[i]);
            sum+= nums[i];
            if(i - j + 1 == k ){
                max = Math.max(max,sum);
            } 
        }
        return max;
    }
}