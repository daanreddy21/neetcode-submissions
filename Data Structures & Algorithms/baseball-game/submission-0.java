
class Solution {
    public int calPoints(String[] operations) {
        int res = 0;
        Stack<Integer> stack = new Stack<>();
        for (String s : operations) {
            if (s.equals("C")) {
                stack.pop();
            }
            else if (s.equals("D")) {
                int r = 2 * stack.peek();
                stack.push(r);
            }
            else if (s.equals("+")) {
                int a = stack.pop();
                int b = a + stack.peek();
                stack.push(a);
                stack.push(b);
            }
            else {
                int n = Integer.parseInt(s);
                stack.push(n);
            }
        }
        for (int sum : stack) {
            res = res + sum;
        }
        return res;
    }
}
