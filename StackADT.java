public class StackADT {
    // Stack interface (ADT specification)
    interface Stack<T> {
        void push(T item);
        T pop();
        T peek();
        boolean isEmpty();
        int size();
    }

    // Array-based implementation
    static class ArrayStack<T> implements Stack<T> {
        private Object[] elements;
        private int top;
        private static final int DEFAULT_CAPACITY = 10;

        public ArrayStack() {
            elements = new Object[DEFAULT_CAPACITY];
            top = -1;
        }

        @Override
        public void push(T item) {
            if (top == elements.length - 1) {
                resize();
            }
            elements[++top] = item;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T pop() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            T item = (T) elements[top];
            elements[top--] = null;  // Help GC
            return item;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return (T) elements[top];
        }

        @Override
        public boolean isEmpty() {
            return top == -1;
        }

        @Override
        public int size() {
            return top + 1;
        }

        private void resize() {
            Object[] newElements = new Object[elements.length * 2];
            System.arraycopy(elements, 0, newElements, 0, elements.length);
            elements = newElements;
        }
    }

    // Node for linked list implementation
    static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    // Linked list-based implementation
    static class LinkedStack<T> implements Stack<T> {
        private Node<T> top;
        private int size;

        public LinkedStack() {
            top = null;
            size = 0;
        }

        @Override
        public void push(T item) {
            Node<T> newNode = new Node<>(item);
            newNode.next = top;
            top = newNode;
            size++;
        }

        @Override
        public T pop() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            T item = top.data;
            top = top.next;
            size--;
            return item;
        }

        @Override
        public T peek() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return top.data;
        }

        @Override
        public boolean isEmpty() {
            return top == null;
        }

        @Override
        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Stack ADT ===");

        // Test array-based stack
        System.out.println("--- Array-Based Stack ---");
        Stack<Integer> arrayStack = new ArrayStack<>();

        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);
        System.out.println("Pushed: 10, 20, 30");
        System.out.println("Size: " + arrayStack.size());
        System.out.println("Peek: " + arrayStack.peek());
        System.out.println("Pop: " + arrayStack.pop());
        System.out.println("Pop: " + arrayStack.pop());
        System.out.println("Size: " + arrayStack.size());

        // Test linked list-based stack
        System.out.println("\n--- Linked List-Based Stack ---");
        Stack<String> linkedStack = new LinkedStack<>();

        linkedStack.push("Java");
        linkedStack.push("Python");
        linkedStack.push("C++");
        System.out.println("Pushed: Java, Python, C++");
        System.out.println("Size: " + linkedStack.size());
        System.out.println("Peek: " + linkedStack.peek());

        System.out.println("\nPopping all elements:");
        while (!linkedStack.isEmpty()) {
            System.out.println("  " + linkedStack.pop());
        }
        System.out.println("Is empty: " + linkedStack.isEmpty());

        // Practical example: balanced parentheses
        System.out.println("\n--- Practical: Check Balanced Parentheses ---");
        System.out.println("'(())' is balanced: " + isBalanced("(())"));
        System.out.println("'({[]})' is balanced: " + isBalanced("({[]})"));
        System.out.println("'((]' is balanced: " + isBalanced("((]"));
    }

    // Helper method using stack
    public static boolean isBalanced(String expr) {
        Stack<Character> stack = new ArrayStack<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
