public class MakeStringGreat {
    public String makeGood(String s) {
        Stack<Character> stack new Stack<>();

        for(char c : s.toCharArray()) {
            if(!stack.isEmpty() && Math.abs(stack.peek() - c) == 32){
                stack.pop();
            }else{
                stack.push(c);
            }
        }

        StringBuilder result = new StringBuilder();
        while(!stack.isEmpty()){// this condition checks if the stack is not empty, meaning there are still characters left to process. If the stack is not empty, it pops the top character from the stack and appends it to the result StringBuilder. This continues until all characters have been processed and the stack is empty. Finally, the result is reversed and converted to a string before being returned.
            result.append(stack.pop());
        }
        return result.reverse().toString();// The reverse() method is called on the StringBuilder to reverse the order of the characters, and then toString() is called to convert the StringBuilder back into a String, which is returned as the final result.
        // the need to reverse the result is because the characters are popped from the stack in reverse order of their original appearance in the input string. By reversing the result, we restore the original order of the characters in the final output.
    }
}