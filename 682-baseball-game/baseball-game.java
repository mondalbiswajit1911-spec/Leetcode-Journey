class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> record = new Stack<>();

        for (String op : operations) {
            if (op.equals("C")) {
                // Remove the previous score
                record.pop();
            } else if (op.equals("D")) {
                // Double the previous score and add it
                record.push(2 * record.peek());
            } else if (op.equals("+")) {
                // Get the top two scores, add them, and push the result
                int top = record.pop();
                int newTop = top + record.peek();
                record.push(top);     // Put the original top score back
                record.push(newTop);  // Add the new combined score
            } else {
                // Convert string number to int and record it
                record.push(Integer.parseInt(op));
            }
        }

        // Sum up all remaining scores in the record
        int totalSum = 0;
        for (int score : record) {
            totalSum += score;
        }
        return totalSum;

    }
}