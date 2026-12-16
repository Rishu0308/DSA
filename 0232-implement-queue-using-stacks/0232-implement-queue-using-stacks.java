class MyQueue {
    Stack<Integer>str1, str2;

    public MyQueue() {
        str1 = new Stack<>();
        str2 = new Stack<>(); 
    }
    
    public void push(int x) {
        str1.push(x);
    }
    
    public int pop() {
        while(str1.size()>1){
            str2.push(str1.pop());
        }
        int data = str1.pop();
        while(!str2.isEmpty()){
            str1.push(str2.pop());
        }

        return data;
    }
    
    public int peek() {
        while(str1.size()>1){
            str2.push(str1.pop());
        }
        int data = str1.peek();
        while(!str2.isEmpty()){
            str1.push(str2.pop());
        }

        return data;
    }
    
    public boolean empty() {
        return str1.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */