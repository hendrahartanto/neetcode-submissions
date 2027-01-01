/*
create map that contain key value pair of open and close brackets
validate manually if current character is open brackets or closed brackets
if open brackets, push it into stack
if closed bracket, check the top of stack, if it is open bracket check the map value validate with current closed bracket
*/

class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>(Map.of(
            '{', '}',
            '[', ']',
            '(', ')'
        ));
        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()){
            if (c == '{' || c == '(' || c == '['){
                stack.push(c);
            } else {
                if (stack.isEmpty() ||
                    map.get(stack.peek()) != c
                ) return false;

                stack.pop();
            }
        }

        if(!stack.isEmpty()) return false;

        return true;
    }
}
