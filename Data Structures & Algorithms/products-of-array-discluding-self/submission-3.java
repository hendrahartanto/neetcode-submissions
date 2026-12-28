/*
use prefix and suffix sum
*/


class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefixSum = new int[n];
        int[] suffixSum = new int[n];

        for(int i = 0; i < n; i++){
            if(i == 0){
                prefixSum[i] = 1;
                suffixSum[i] = 1;
            } else {
                prefixSum[i] = prefixSum[i - 1] * nums[i - 1];
                suffixSum[i] = suffixSum[i - 1] * nums[n - i];
            }
        }

        int[] res = new int[n];
        for(int i = 0; i < n; i ++){
            res[i] = prefixSum[i] * suffixSum[n - 1 - i];
        }

        return res;
    }
}  
