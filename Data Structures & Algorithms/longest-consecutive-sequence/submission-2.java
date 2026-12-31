/*
first thought of solution is sorting (the brute force way), let me think of more optimal solution... O(n)
i already saw the hint:
- convert the array to hashset so that we can use 0(1) operations to check if specific value exists
- identify start of sequence (if val - 1 exists?)
- if it is a start of sequence loop to check the next val exists or not
*/

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int max = 0;
        for(int val : set){
            if(set.contains(val - 1)) continue;

            int count = 0;
            int curr = val;
            while(set.contains(curr++)){
                count++;
            }
            if(count > max){
                max = count;
            }
        }

        return max;
    }
}
