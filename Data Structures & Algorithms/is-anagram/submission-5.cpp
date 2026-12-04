/* 
redo for refreshing
--------------------
store each character into hashmap counter
i think we can compare 2 hashmap directly
*/
class Solution {
public:
    bool isAnagram(string s, string t) {
        unordered_map<char, int> hashMapS;
        unordered_map<char, int> hashMapT;

        for(char c : s){
            hashMapS[c]++;
        }
        
        for(char c : t){
            hashMapT[c]++;
        }

        if(hashMapS == hashMapT) return true;

        return false;
    }
};
