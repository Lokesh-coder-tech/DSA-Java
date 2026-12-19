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

    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class StackUsingLinkedlist{
      Node head;
      void push(int value){
          Node newNode = new Node(value);
          newNode.next = head;
          head = newNode;
      }
      void pop(){
          if(head == null){
              System.out.println("Stack is empty or underflow");
              return;
          }
          head = head.next;
      }
      int peek() {
          if(head == null){
              System.out.println("Stack is underflow");
              return -1;
          }
          return head.data;
      }
      void isEmpty(){
          if(head == null){
              System.out.println("Stack is Empty");
          }else{
              System.out.println("Stack is not empty");
          }
      }
      void printStack(){
          Node current = head;
          while(current != null){
              System.out.println(current.data);
              current = current.next;
          }
          System.out.println("null");
      }
    }

    public static void main(String[] args) {
//        StackUsingArray e = new StackUsingArray();
//        e.push(10);
//        e.push(20);
//        e.push(30);
//        e.push(40);
//        e.push(50);
//        System.out.println("Removed element: " + e.pop());
//        e.printStack();
//        System.out.println("The top element is: " + e.peek());
//        e.isEmpty();

        StackUsingLinkedlist l = new StackUsingLinkedlist();
        l.push(10);
        l.push(20);
//        l.printStack();
//        l.pop();
        l.printStack();
        System.out.println(l.peek());
        l.isEmpty();

    }
}
