public class Stack {

    static class StackUsingArray{
        int[] arr = new int[5];
        int top = -1;

        void push(int value){
            if(top == arr.length-1){
                System.out.println("Stack Overflow");
                return;
            }
            top++;
            arr[top] = value;
        }
        int pop(){
            if(top == -1){
                System.out.println("Stack Underflow");
                return -1;
            }
            int removed = arr[top];
            top--;
            return removed;
        }
        int peek(){
            if(top == -1){
                System.out.println("Stack is Empty");
                return -1;
            }
            return arr[top];
        }
        void isEmpty(){
            if(top == -1){
                System.out.println("Stack is Empty");
            }else{
                System.out.println("Stack is not Empty");
            }
        }
        void printStack(){
            if (top == -1) {
                System.out.println("Stack is Empty");
                return;
            }
            for(int i=top; i>=0; i--){
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        StackUsingArray e = new StackUsingArray();
        e.push(10);
        e.push(20);
        e.push(30);
        e.push(40);
        e.push(50);
        e.push(60);
//        System.out.println("Removed element: " + e.pop());
        e.printStack();
        System.out.println("The top element is: " + e.peek());
        e.isEmpty();

    }
}
