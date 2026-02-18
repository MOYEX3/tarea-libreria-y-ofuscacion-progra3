package pilas; // <--- ¡Dirección simple!

public class StackLinked<T> {
    private Node<T> top;
    private int size;

    public StackLinked() {
        this.top = null;
        this.size = 0;
    }

    public void initStack(T value) {
        this.top = new Node<>(value);
        this.size = 1;
    }

    public void push(T value) {
        Node<T> newNode = new Node<>(value);
        if (this.top == null) {
            this.top = newNode;
        } else {
            newNode.setNext(this.top);
            this.top = newNode;
        }
        size++;
    }

    public T pop() {
        if (isEmpty()) return null;
        T value = top.getValue();
        top = top.getNext();
        size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) return null;
        return top.getValue();
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
    
    // Métodos extra
    public int getCount() { return size; }
    
    public Node<T> getNodeInit() {
        if (isEmpty()) return null;
        Node<T> current = top;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        return current;
    }
}