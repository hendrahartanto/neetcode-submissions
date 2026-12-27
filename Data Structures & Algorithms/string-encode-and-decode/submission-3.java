/*
the main objective is to decode and encode list of strings to string and back to list of string
so we have to find a way to find a boundary of each strings
at the start of string sequence put the length and separator character, the separator char is used to prevent getting the lenght wrong if the start of the string is also a number
*/


class Solution {

    public String encode(List<String> strs) {
        String encoded = "";
        for (String str : strs){
            encoded = encoded + str.length() + "#" + str;
        }
        
        return encoded;
    }

    public List<String> decode(String str) {
        int index = 0;
        List<String> res = new ArrayList<>();

        while(index < str.length()){
            int endIndex = str.indexOf('#', index); // start searching at index
            int length = Integer.parseInt(str.substring(index, endIndex));
            
            String word = str.substring(endIndex + 1, endIndex + 1 + length);
            res.add(word);
            
            index = endIndex + 1 + length; // update the current index to be at the next of end of current word
        }

        return res;
    }
}
