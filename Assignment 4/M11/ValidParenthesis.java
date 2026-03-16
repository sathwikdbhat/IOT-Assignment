/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid. An input string is valid if:
1] Open brackets must be closed by the same type of brackets. 
2] Open brackets must be closed in the correct order. 
3] Every close bracket has a corresponding open bracket of the same type.
*/

import java.util.Stack;

public class ValidParenthesis {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                if ((c == ')' && top != '(') || 
                    (c == '}' && top != '{') || 
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParenthesis solution = new ValidParenthesis();

        String test1 = "()[]{}";
        String test2 = "([)]";
        String test3 = "{[]}";

        System.out.println("Test 1: " + solution.isValid(test1));
        System.out.println("Test 2: " + solution.isValid(test2));
        System.out.println("Test 3: " + solution.isValid(test3));
    }
}