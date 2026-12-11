
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> res = new Stack<>();
        
        for (String token : tokens) {
            if (token.equals("+")) {
                res.push(res.pop() + res.pop());
            } else if (token.equals("-")) {
                int b = res.pop();
                int a = res.pop();
                res.push(a - b);
            } else if (token.equals("*")) {
                res.push(res.pop() * res.pop());
            } else if (token.equals("/")) {
                int b = res.pop();
                int a = res.pop();
                res.push(a / b);
            } else {
                res.push(Integer.parseInt(token));
            }
        }
        
        return res.pop();
    }
}