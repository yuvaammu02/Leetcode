// Last updated: 24/12/2026, 09:13:22
1class MinStack {
2    Stack<Integer> s ;
3    Stack<Integer> minstack;
4
5    public MinStack() {
6        s = new Stack<>();
7        minstack = new Stack<>();
8    }
9    
10    public void push(int value) {
11        s.push(value);
12        if(minstack.isEmpty() || value <= minstack.peek()){
13            minstack.push(value);
14        }
15    }
16    
17    public void pop() {
18        if (s.peek().equals(minstack.peek())) {
19            minstack.pop();
20        }
21        s.pop();
22       }   
23    
24    public int top() {
25        return s.peek();
26    }
27    public int getMin() {
28        return minstack.peek();
29    }
30}
31
32/**
33 * Your MinStack object will be instantiated and called as such:
34 * MinStack obj = new MinStack();
35 * obj.push(value);
36 * obj.pop();
37 * int param_3 = obj.top();
38 * int param_4 = obj.getMin();
39 */