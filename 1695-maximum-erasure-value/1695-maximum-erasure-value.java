// class Solution {
//     public int maximumUniqueSubarray(int[] nums) {
//         int max = 0;
//         int sum = 0;
//         int j = 0;
//         HashSet<Integer> set = new HashSet<>();
//         for(int i = 0;i < nums.length;i++){
//             while(set.contains(nums[i])){
//                 set.remove(nums[j]);
//                 sum-= nums[j];
//                 j++;
//             }
//             set.add(nums[i]);
//             sum+= nums[i];
//             max = Math.max(max,sum);
//         }
//         return max;
//     }
// }

class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int max = 0;
        int sum = 0;
        int j = 0;
        int[] freq=new int[10001];
        for(int i = 0;i < nums.length;i++){
            while(freq[nums[i]]!= 0){
                freq[nums[j]]--;
                sum-= nums[j];
                j++;
            }
            freq[nums[i]]++;
            sum+= nums[i];
            max = Math.max(max,sum);
        }
        return max;
    }
}