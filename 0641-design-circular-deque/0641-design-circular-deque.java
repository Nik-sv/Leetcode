class MyCircularDeque {

    class Node {
        int val;
        Node prev, next;

        Node(int val) {
            this.val = val;
        }
    }

    Node front, rear;
    int size, capacity;

    public MyCircularDeque(int k) {
        capacity = k;
        size = 0;
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;

        Node node = new Node(value);

        if (isEmpty()) {
            front = rear = node;
        } else {
            node.next = front;
            front.prev = node;
            front = node;
        }

        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;

        Node node = new Node(value);

        if (isEmpty()) {
            front = rear = node;
        } else {
            rear.next = node;
            node.prev = rear;
            rear = node;
        }

        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;

        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
        }

        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;

        rear = rear.prev;
        size--;

        if (rear == null) {
            front = null;
        } else {
            rear.next = null;
        }

        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : front.val;
    }

    public int getRear() {
        return isEmpty() ? -1 : rear.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}