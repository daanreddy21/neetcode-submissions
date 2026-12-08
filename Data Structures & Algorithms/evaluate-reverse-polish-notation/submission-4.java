class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (int k = 0; k < tokens.length; k++) {
            if (tokens[k].equals("+")) {
                int a = stack.pop();
                int b=stack.pop();
                stack.push(a+b);
            } else if (tokens[k].equals("-")) {
                int a = stack.pop();
                int b=stack.pop();
                stack.push(b-a);
            } else if (tokens[k].equals("*")) {
                int a = stack.pop();
                int b=stack.pop();
                stack.push(a*b);
            } else if (tokens[k].equals("/")) {
                int a = stack.pop();
                int b=stack.pop();
                stack.push(b/a);
            }else{
                stack.push(Integer.parseInt(tokens[k]));
            }
        }
        return stack.pop();
    }
}