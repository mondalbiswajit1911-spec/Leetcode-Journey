class Solution {
    public int maxDepth(String s) {
        Stack<Integer> stack = new Stack<>();
        int count = 0;
        int max = 0;
        for(int i =0; i< s.length(); i++){
            char c = s.charAt(i);

            if(c == '('){
                stack.push(i);
                count++;
            }else if(c == ')'){
                if(!stack.isEmpty()){
                    stack.pop();
                    count--;
                }
            }else{
                stack.push(i);
            }
            max = Math.max(max, count);
        }
        return max;
    }
}