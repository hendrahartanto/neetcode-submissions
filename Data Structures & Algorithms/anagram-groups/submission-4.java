/*
the first solution that pops in my head is to use hashmap as a key of another hashmap (but i think this solution is discouraged) or maybe use int array (character frequencies) as the key

note:
i already thought of the solution using the character + frequency as the key, but i just lacked the knowledge of Java syntax to make it
*/

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            int[] charFreq = new int[26];

            for(char c : str.toCharArray()){
                charFreq[c - 'a']++;
            }

            String key = Arrays.toString(charFreq);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
