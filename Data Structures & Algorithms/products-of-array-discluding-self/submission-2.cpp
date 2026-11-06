/*
resolve 1
--------------
make 2 array
- first array store the prefix sum except the last element
- second array store the suffix sum except the first element

loop each element in array and multiply each values in the array
*/

class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> prefix(n, 1);
        vector<int> suffix(n, 1);
        vector<int> ans;

        for(int i = 0; i < n-1; i++){
            prefix[i+1] = prefix[i] * nums[i];
            suffix[n-2-i] = suffix[n-i-1] * nums[n-1-i];
        }

        for(int i = 0; i < n; i++){
            ans.push_back(prefix[i] * suffix[i]);
        }

        return ans;
    }
};
