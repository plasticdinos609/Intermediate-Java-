package dataStructures;

@SuppressWarnings("unchecked")
public class circularQueue<T extends Comparable<T>> {

    protected T[] circularQueue;
    protected int front;
    protected int rear;
    protected int size;
    protected int capacity;

    public circularQueue() {
        size = 0;
        front = 0;
        rear = 0;
        capacity = 1;
        circularQueue = (T[]) new Comparable[capacity];
    }

    public void enqueue(T element) {
        if (size == capacity)
            resize(2 * capacity);
        circularQueue[rear] = element;
        rear = (rear + 1) % capacity;
        size++;
    }

    public T dequeue() {
        T element = circularQueue[front];
        front = (front + 1) % capacity;
        size--;
        if (size == capacity / 4)
            resize(capacity / 2);
        return element;
    }

    public T peek() {
        return circularQueue[front];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    protected void resize(int newCapacity) {
        if (newCapacity < 1)
            newCapacity = 1;
        var newQueue = (T[]) new Comparable[newCapacity];
        for (int i = 0; i < size; i++)
            newQueue[i] = circularQueue[(front + i) % capacity];
        circularQueue = newQueue;
        capacity = newCapacity;
        front = 0;
        rear = size;
    }
}
