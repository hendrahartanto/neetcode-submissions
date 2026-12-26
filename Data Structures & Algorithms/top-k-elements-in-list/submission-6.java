/*
use bucket sort -> use frequency as the key, and the list of nums of value with that frequency
create an array the size is the num.length because that is the max frequency possible of one value
*/


class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[k];
        List<List<Integer>> freqBucket = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            freqBucket.add(new ArrayList<>());
        }
        
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            freqBucket.get(entry.getValue()).add(entry.getKey());
        }

        int currIdx = 0;
        for(int i = n; i > 0; i--){
            for(int val : freqBucket.get(i)){
                res[currIdx++] = val;
                if(currIdx >= k){
                    return res;
                }
            }
        }

        return res;
    }
}
