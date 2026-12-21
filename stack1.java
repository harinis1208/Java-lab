import java.util.*;

class MyStack {
    int size;
    int pos;
    int[] arr;

    MyStack(int size) {
        this.size = size;
        this.pos = -1;
        this.arr = new int[size];
    }

    void push(int num) {
        if (pos == size - 1) {
            System.out.println("Stack is full");
            return;
        }
        pos++;
        arr[pos] = num;
    }

    int pop() {
        if (pos == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        int num = arr[pos];
        pos--;
        return num;
    }

    int peek() {
        if (pos == -1) {
            System.out.println("Stack is empty");
            return -1;

        }
        return arr[pos];
    }

    boolean empty() {
        return pos == -1;

    }
}

public class stack1 {
    public static void main(String[] args) {
        MyStack stack = new MyStack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.empty());
    }

}
