package dataStructures;

public class queueStack<T extends Comparable<T>> { 
private final queue<T> Stack;

    public queueStack()    { Stack = new queue<>(); }

    public void push(T element) { Stack.enqueue(element); }
    public T pop()              { return Stack.dequeue(); }
    public T peek()              { return Stack.peek(); }
    public int size()          { return Stack.size(); }
    public boolean isEmpty()    { return Stack.isEmpty(); }
}


