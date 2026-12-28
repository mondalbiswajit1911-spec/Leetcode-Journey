class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Integer> stack = new Stack<>();
        int unmatchedClose = 0;
        for(int i =0; i< s.length(); i++){
            char c = s.charAt(i);

            if(c == '('){
                stack.push(i);
            }else if(c == ')'){
                if(!stack.isEmpty()){
                    stack.pop();
                }else {
                    unmatchedClose++; 
                }
            }
        }
        return stack.size() +unmatchedClose ;
        
    }
}