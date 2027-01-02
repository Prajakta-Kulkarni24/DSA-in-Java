/* Title : Subarrays With Max in Range 
   Approach : Sliding Window (Two Pass Counting)
   Time Complexity: O(n)
   Space Complexity: O(1)
 */ 

class Solution {
     int countSubarrays(int[] arr, int k1, int k2) {
        int count1 = 0, count2 = 0;
        int len1 = 0, len2 = 0;
        // code here
        
        
        for(int num : arr) {
            if(num <= k2) {
                len1++;
                count1 += len1;
            } else {
                len1 = 0;
            }
            
            if (num < k1) {
                len2++;
                count2 += len2;
            } else {
                len2 = 0;
            }
        }
        
        return count1 - count2;
    }
    
}
