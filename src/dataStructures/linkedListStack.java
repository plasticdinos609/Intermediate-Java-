package dataStructures;

public class linkedListStack<T extends Comparable<T>> {
    private final LinkedList<T> Stack;

    public linkedListStack()    { Stack = new LinkedList<>(); }

    public void push(T element) { Stack.add(element); }
    public T pop()              { return Stack.remove(Stack.size()-1); }
    public T peek()              { return Stack.get(Stack.size()-1); }
    public int size()          { return Stack.size(); }
    public boolean isEmpty()    { return Stack.isEmpty(); }
}
