class Solution {
    public String clearDigits(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // Pop the closest non-digit to its left
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Push non-digits onto the stack
                stack.push(c);
            }
        }

        // Build the final string from remaining characters in the stack
        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }

        return sb.toString();


        // StringBuilder sb = new StringBuilder();

        // for (char c : s.toCharArray()) {
        //     if (Character.isDigit(c)) {
        //         // Delete the closest non-digit to its left (if one exists)
        //         if (sb.length() > 0) {
        //             sb.deleteCharAt(sb.length() - 1);
        //         }
        //     } else {
        //         sb.append(c);
        //     }
        // }

        // return sb.toString();
    }
}