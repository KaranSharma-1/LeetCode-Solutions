// class Solution {
//     public int maxVowels(String s, int k) {
//         int max = 0;
//         int j = 0;
//         int count = 0;
//         for(int i = 0;i < s.length();i++){
//             if(s.charAt(i) == 'a' ||s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u'){
//                 count++;
//             }
//             while(i - j + 1 > k){
//                 if(s.charAt(j) == 'a' ||s.charAt(j) == 'e' ||s.charAt(j) == 'i' ||s.charAt(j) == 'o' ||s.charAt(j) == 'u'){
//                 count--;
//             }
//                 j++;
//             }
//             if(i - j + 1 == k){
//                 max = Math.max(max,count);
//             }
//         }
//         return max;
//     }
// }

class Solution {
    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) count++;            // andar aaya
            if (i >= k && isVowel(s.charAt(i - k))) count--;  // bahar gaya
            if (i >= k - 1) {                              // window poori ban chuki
                max = Math.max(max, count);
                if (max == k) return max;                  // early exit
            }
        }
        return max;
    }
}