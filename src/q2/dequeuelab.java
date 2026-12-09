package q2;

import dataStructures.*;

public class dequeuelab {
    public static void main(String[] args) {

        var deq = new Deque<Integer>();
        for (int i = 0; i < 10; i++)
            deq.enqueueFront(i);
        for (int i = 10; i < 20; i++)
            deq.enqueueRear(i);

        System.out.println(deq.size());
        System.out.println(deq.peekFront());
        System.out.println(deq.peekRear());
        System.out.println(deq.dequeueFront());
        System.out.println(deq.dequeueRear());
        System.out.println(deq.size());

        var rand = new java.util.Random(42);
        for (int i = 0; i < 50; i++)
            deq.enqueueFront(rand.nextInt(50));
        for (int i = 0; i < 48; i++)
            deq.dequeueFront();

        System.out.println("New size: " + deq.size());
        System.out.println(deq.peekFront());
        System.out.println(deq.peekRear());
    }
}
/*
 * 20
 * 9
 * 19
 * 9
 * 19
 * 18
 * New size: 20
 * 13
 */