/*
ARRAYBLOCKINGQUEUE:-
-> ArrayBlockingQueue is a THREAD-SAFE, BLOCKING and BOUNDED queue. It stores data in an ARRAY of FIXED size and follows FIFO (First In First Out)
   If the queue is FULL, a thread that wants to add can WAIT. If the queue is EMPTY, a thread that wants to take can WAIT
   Real life example: a counter with a fixed number of waiting chairs (say 5). If all 5 chairs are full, a new person waits outside (put waits).
   If no person is waiting, the staff member waits for the next person (take waits). Persons are served in the order they came
-> Blocking means the thread is paused (sleeps) and does not use CPU, until the situation changes (space is free or an element arrives) or the time is over
-> Class hierarchy: ArrayBlockingQueue extends AbstractQueue. It implements BlockingQueue and Serializable
   BlockingQueue extends Queue. Queue extends Collection
   So it is a BlockingQueue directly, and a Queue indirectly
   It is NOT a Deque (no addFirst, pollLast, push, pop) and NOT a List
-> It is available since Java 1.5 (package java.util.concurrent)
-> We create the object with the BlockingQueue reference
   ex: BlockingQueue<String> q = new ArrayBlockingQueue<>(5);          -> Queue + BlockingQueue methods (put, take, drainTo etc.)
   ex: Queue<String> q = new ArrayBlockingQueue<>(5);                  -> only Queue methods (put, take, drainTo are hidden)
   ex: ArrayBlockingQueue<String> q = new ArrayBlockingQueue<>(5);     -> all methods
-> To use the waiting methods (put, take, timed offer and timed poll) we need the BlockingQueue or ArrayBlockingQueue reference
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: BlockingQueue<Integer> q = new ArrayBlockingQueue<Integer>(10);
-> Must import java.util.concurrent.BlockingQueue, java.util.concurrent.ArrayBlockingQueue (and java.util.concurrent.TimeUnit for timed methods)
-> ArrayBlockingQueue has 3 constructors:
   ArrayBlockingQueue(int capacity)                              -> fixed capacity, non-fair
   ArrayBlockingQueue(int capacity, boolean fair)                -> fixed capacity, fair or non-fair (fair = true gives FIFO order to waiting threads)
   ArrayBlockingQueue(int capacity, boolean fair, Collection c)  -> fixed capacity, fair or non-fair, and copy elements from another collection
-> The capacity MUST be given. There is no constructor without capacity (LinkedBlockingQueue has one)
-> Capacity must be 1 or more, else IllegalArgumentException. With the Collection constructor, the capacity must be at least the size of the collection, else IllegalArgumentException
-> The capacity can NEVER change after creation. The queue does not grow *
-> We can directly print the object: System.out.println(q);  The FIRST element in the print is the FRONT (head)
-> It allows duplicate elements
-> It does NOT allow null. put, add or offer of null gives NullPointerException
   (poll() and peek() return null to say "queue is empty", so null elements would confuse)
-> It does not override equals() and hashCode(). So equals() compares object reference, not elements
-> No index methods: no get(index), set(index, e), add(index, e), indexOf()
-> No clone() method

STRUCTURE (front and rear):-
   add / offer / put  (REAR)                                    remove / poll / take  (FRONT)
          |                                                             |
          v                                                             v
   REAR (tail) -> [ D ] [ C ] [ B ] [ A ] -> FRONT (head)        the first element added (A) comes out first
   Capacity is fixed. When all places are filled, the queue is FULL

BLOCKINGQUEUE METHODS IN ARRAYBLOCKINGQUEUE:-
-> Every operation has 4 forms (Queue has only 2 forms, BlockingQueue adds 2 more forms)
   Form 1 -> throws an exception if the operation cannot be done now
   Form 2 -> returns a special value (null or false) if the operation cannot be done now
   Form 3 -> BLOCKS (waits as long as needed) until the operation can be done
   Form 4 -> waits only for the given time, then gives up and returns the special value

   | Operation         | Throws exception | Special value | Blocks (waits)  | Times out                |
   | Insert at rear    | add(e)           | offer(e)      | put(e)          | offer(e, time, unit)     |
   | Remove from front | remove()         | poll()        | take()          | poll(time, unit)         |
   | Read the front    | element()        | peek()        | (not available) | (not available)          |

-> Exceptions:
   add() throws IllegalStateException ("Queue full") when the queue is full
   remove() and element() throw NoSuchElementException when the queue is empty
   add(), put() and offer() throw NullPointerException for null
-> Special values: offer(e) returns false when full. poll() and peek() return null when empty
-> Blocking and timed methods (put, take, offer with time, poll with time) throw InterruptedException, so we must use try-catch or throws
   If a waiting thread is interrupted, it stops waiting and gets the InterruptedException
-> peek() and element() never wait

-> Other methods:
   remainingCapacity()            -> returns how many more elements can be added without blocking (capacity - size)
   drainTo(Collection c)          -> removes ALL available elements from the queue and adds them to the given collection. Returns the number of elements moved
   drainTo(Collection c, int max) -> same, but moves at most max elements
   remove(Object)                 -> removes one occurrence of the given element (different from remove() without argument)
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream()
-> No descendingIterator() and no reversed() (not a Deque, not a List)

FAIRNESS:-
-> fair = false (default): when the queue becomes available, the waiting threads get the lock in ANY order. Higher speed, but a thread may wait a very long time (starvation)
-> fair = true: waiting threads get the lock in FIFO order (the thread that waited longest goes first). No starvation, but the speed (throughput) is lower
   ex: new ArrayBlockingQueue<>(5, true)
-> Fairness is only about the order of waiting THREADS. The queue ELEMENTS are always FIFO in both cases
-> Fairness is available in ArrayBlockingQueue. LinkedBlockingQueue and LinkedBlockingDeque have no fairness option

THREAD SAFETY AND LOCK:-
-> ArrayBlockingQueue uses ONE ReentrantLock for all operations (put, take, peek, size, contains etc.)
   Only one thread can use the queue at a time. So it is thread-safe, but it is NOT lock-free (ConcurrentLinkedQueue is lock-free)
   A producer and a consumer cannot work at the same time (LinkedBlockingQueue has 2 locks, so they can)
-> The lock has 2 conditions:
   notEmpty -> threads that called take() or poll(time) wait here when the queue is empty
   notFull  -> threads that called put() or offer(time) wait here when the queue is full
-> How waiting works:
   take() on an empty queue: the thread calls notEmpty.await(). While waiting, it RELEASES the lock, so other threads can add elements
   When another thread adds an element, it calls notEmpty.signal(), the waiting thread wakes up, takes the lock again and takes the element
   put() on a full queue works the same way with notFull. When an element is removed, notFull.signal() wakes a waiting putter
-> Single operations are atomic. size() is accurate at that moment and takes O(1) (it keeps a count)
-> Compound operations are NOT atomic (check then act)
   EX: if (q.remainingCapacity() > 0) q.add(x);   -> another thread may fill the queue between the check and the add, so add() can still throw IllegalStateException
   Better: boolean added = q.offer(x);            -> one atomic operation, returns false if full
-> addAll() may add some elements and then throw IllegalStateException when the queue becomes full
-> Iterators are WEAKLY CONSISTENT. They never throw ConcurrentModificationException. They may or may not show changes made after the iterator was created. iterator remove() is supported
-> Memory consistency: putting an element in one thread happens-before another thread takes that element

INTERNAL STORAGE:-
-> ArrayBlockingQueue stores data in a normal array, used as a CIRCULAR array, with a fixed length equal to the capacity
-> The whole array is created at the time of object creation, so the memory for all places is used from the start (even for an empty queue)
-> It keeps 3 things: takeIndex (position of the FRONT element), putIndex (position where the next element will be placed), and count (number of elements)
-> Circular means: when takeIndex or putIndex reaches the end of the array, it goes back to index 0
   EX: BlockingQueue<String> q = new ArrayBlockingQueue<>(5);       capacity = 5
   q.put("A");  q.put("B");  q.put("C");

   Index:  0    1    2    3    4
          [ A ][ B ][ C ][ - ][ - ]       takeIndex = 0, putIndex = 3, count = 3
            ^ front          ^ next put

   q.put("D");  q.put("E");   -> putIndex goes back to 0, count = 5, the queue is FULL
          [ A ][ B ][ C ][ D ][ E ]       takeIndex = 0, putIndex = 0

   q.take();    -> A is taken, takeIndex moves to 1, count = 4
          [ - ][ B ][ C ][ D ][ E ]       takeIndex = 1, putIndex = 0

   q.put("F");  -> F is placed at putIndex 0, putIndex moves to 1, count = 5, FULL again
          [ F ][ B ][ C ][ D ][ E ]       takeIndex = 1, putIndex = 1
   The queue order from the front is: B, C, D, E, F   (reading from takeIndex and going around the end)

-> offer("G") now returns false (full). add("G") throws IllegalStateException. put("G") makes the thread WAIT
-> put / offer / add: take the lock, place the element at putIndex, move putIndex, increase count, signal notEmpty, release the lock
-> take / poll / remove: take the lock, read the element at takeIndex, set that place to null, move takeIndex, decrease count, signal notFull, release the lock
-> No shifting of elements happens in put or take. Only the index moves
-> peek / element: just read the element at takeIndex. Nothing changes
-> contains(), remove(Object): start from the front and check element by element. That is why they are slow, O(n)
   remove(Object) from the middle also shifts the later elements
-> The elements are stored next to each other, and there are no node objects, so less memory per element and less work for the garbage collector than LinkedBlockingQueue

OPERATIONS (time):-
-> add(), offer(), put(), poll(), take(), remove(), peek(), element() -> O(1) (plus the time to get the lock, and the waiting time if the queue is full or empty)
-> size(), isEmpty(), remainingCapacity()                              -> O(1)
-> contains(), remove(Object)                                          -> O(n)
-> drainTo()                                                           -> O(n) for the number of elements moved

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> No listIterator() and no descendingIterator()
-> Weakly consistent iterator, so changing the queue while looping does NOT give ConcurrentModificationException (ArrayDeque and LinkedList give it)
-> toString() is taken under the lock, so it shows a consistent snapshot of the elements

REAL TIME USES:-
-> PRODUCER and CONSUMER with a fixed size buffer: producers put tasks, consumers take tasks. The fixed capacity stops fast producers from filling the memory (back pressure)
-> Thread pool task list (ThreadPoolExecutor can use ArrayBlockingQueue as its work queue)
-> Logging or event buffer between threads, where the writer waits when the buffer is full
-> Rate control: when the consumer is slow, the producer is automatically slowed down, because put() waits
-> When fairness is needed (no thread should wait forever)

ADVANTAGE:-
-> Thread-safe, and threads can WAIT (put, take) without a manual wait / notify loop
-> Bounded with a FIXED capacity, so the memory use is predictable and back pressure is automatic
-> Array based: less memory per element, no node objects, less garbage collection work
-> Fairness option (no starvation of waiting threads)
-> Timed methods (offer and poll with time) avoid waiting forever
-> size() is accurate and O(1)
-> Iterators never throw ConcurrentModificationException

DISADVANTAGE:-
-> Capacity is fixed, so it can never grow. We must choose the capacity correctly in advance
-> The whole array is created at the start, so memory is used even when the queue is empty (a big capacity wastes memory)
-> Uses ONE lock for put and take, so a producer and a consumer cannot work at the same time. Throughput is lower than LinkedBlockingQueue (2 locks) when many threads are used
-> No null allowed
-> Blocking methods throw InterruptedException, so the code needs try-catch
-> A thread that waits forever (take on an empty queue that no one fills) can hang the program
-> Only one end for adding (rear) and one end for removing (front). For both ends use LinkedBlockingDeque
-> No access by index
-> equals() compares object reference, not elements
-> No clone() and no priority order

NOTE:-
-> Use ArrayBlockingQueue when a bounded buffer with a fixed size is needed, or when fairness is needed. Use LinkedBlockingQueue when a higher speed with many producers and consumers is needed
-> Always choose the capacity based on the work: too small makes threads wait too much, too big wastes memory and hides slow consumers
-> Prefer offer / poll with time, so a thread never waits forever. Use put / take only when waiting forever is really the requirement
-> Do not call take() or put() in a program that has only one thread. It will wait forever, because no one can change the queue
-> Prefer offer() (check the boolean) instead of remainingCapacity() followed by add()
-> Use add() / remove() / element() when a full or empty queue should be treated as an error
-> Use fair = true only when starvation is a real problem, because it reduces the speed
-> If we need both ends use LinkedBlockingDeque. If we need priority order with waiting use PriorityBlockingQueue. If we need no waiting and no limit use ConcurrentLinkedQueue
-> To copy it use the constructor with Collection (capacity must be at least the collection size). There is no clone()
*/
package com.corejava.c10_collections.QueueInterface.BlockingQueueInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class ArrayBlockingQueueClass
{
    public static void main(String args[]) throws InterruptedException
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- ArrayBlockingQueue constructors (3) -----------------
        // Capacity MUST be given and it can never change. There is no constructor without capacity
        // Use BlockingQueue reference to get Queue + BlockingQueue methods (put, take, drainTo etc.)
        // With Queue reference the blocking methods are hidden. There is no clone() method in this class

        // 1) ArrayBlockingQueue(int capacity) -> fixed capacity, non-fair
        BlockingQueue<String> c1 = new ArrayBlockingQueue<String>(5);
        System.out.println("ArrayBlockingQueue(5) -> remainingCapacity : " + c1.remainingCapacity());

        // 2) ArrayBlockingQueue(int capacity, boolean fair) -> fair = true gives FIFO order to waiting threads
        BlockingQueue<String> c2 = new ArrayBlockingQueue<String>(5, true);
        System.out.println("ArrayBlockingQueue(5, true) -> remainingCapacity : " + c2.remainingCapacity());

        // 3) ArrayBlockingQueue(int capacity, boolean fair, Collection c) -> copy elements, capacity must be at least the collection size
        BlockingQueue<String> c3 = new ArrayBlockingQueue<String>(3, false, list1);
        System.out.println("ArrayBlockingQueue(3, false, Collection) : " + c3 + ", remainingCapacity : " + c3.remainingCapacity());

        try
        {
            new ArrayBlockingQueue<String>(2, false, list1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("Capacity less than collection size gives : " + e);
        }
        try
        {
            new ArrayBlockingQueue<String>(0);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("ArrayBlockingQueue(0) gives : " + e);
        }

        // Main queue with capacity 20
        BlockingQueue<String> q = new ArrayBlockingQueue<String>(20);

        // ----------------- Add element at rear (add()) returns true, throws IllegalStateException if queue is full -----------------
        System.out.println("add() returns : " + q.add("Ram"));
        q.add("Sita");
        q.add("Arun");
        q.add("Divya");
        q.add("Ram");
        q.add("Kavi");
        System.out.println("Queue elements in q : " + q);

        // ----------------- Add element at rear (offer()) returns false if queue is full, no waiting -----------------
        System.out.println("offer() returns : " + q.offer("Mani"));

        // ----------------- Add all elements of another collection at rear (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        q.addAll(extra);
        System.out.println("Add all elements of another collection : " + q);

        // ----------------- Add element at rear, WAITS if queue is full (put()) -----------------
        q.put("Anu");
        System.out.println("After put(\"Anu\") : " + q);

        // ----------------- Add element at rear, waits only for the given time (offer(e, time, unit)) returns false if time is over -----------------
        System.out.println("offer(\"Vijay\", 1, SECONDS) returns : " + q.offer("Vijay", 1, TimeUnit.SECONDS));
        System.out.println("Queue after all adds : " + q);

        // ----------------- Display queue elements using enhanced for loop(one by one) front to rear -----------------
        System.out.println("Queue elements display one by one using enhanced for loop : ");
        for(String name : q)
        {
            System.out.println(name);
        }

        // ----------------- Get the front element without removing (peek()) returns null if queue is empty, never waits -----------------
        System.out.println("peek() : " + q.peek());

        // ----------------- Get the front element without removing (element()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("element() : " + q.element());

        // ----------------- Checking whether element present in queue (contains()) -----------------
        System.out.println("Checking whether element present in queue : " + q.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + q.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) ArrayBlockingQueue does not override equals(), so it compares object reference, not elements -----------------
        BlockingQueue<String> same = new ArrayBlockingQueue<String>(20, false, q);
        System.out.println("Check whether 2 objects are equal (same elements) : " + q.equals(same));   // false
        System.out.println("Check object equals itself : " + q.equals(q));                           // true

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + q.getClass());

        // ----------------- Find hashcode of queue (hashCode()) based on object reference -----------------
        System.out.println("Find hashcode of queue : " + q.hashCode());

        // ----------------- Find number of elements in queue (size()) O(1) and accurate -----------------
        System.out.println("Find number of elements in queue : " + q.size());

        // ----------------- Check whether queue is empty (isEmpty()) -----------------
        System.out.println("Check whether queue is empty : " + q.isEmpty());

        // ----------------- Find how many more elements can be added without blocking (remainingCapacity()) capacity - size -----------------
        System.out.println("Find remaining capacity : " + q.remainingCapacity());   // 20 - 11 = 9

        // ----------------- Convert queue to String (toString()) -----------------
        System.out.println("Convert queue to String : " + q.toString());

        // ----------------- Convert queue to Array (toArray()) -----------------
        Object[] arr = q.toArray();
        System.out.println("Convert queue to Array : " + Arrays.toString(arr));

        // ----------------- Convert queue to String Array (toArray(new String[0])) -----------------
        String[] strArr = q.toArray(new String[0]);
        System.out.println("Convert queue to String Array : " + Arrays.toString(strArr));

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original queue is not changed
        System.out.println("Names starting with R using stream() : ");
        q.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Copy queue using constructor (no clone() in this class, capacity must be at least the size) -----------------
        BlockingQueue<String> copy = new ArrayBlockingQueue<String>(20, false, q);
        System.out.println("Copy of queue using constructor : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Remove the front element and return it (remove()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("remove() : " + q.remove());

        // ----------------- Remove the front element and return it (poll()) returns null if queue is empty, no waiting -----------------
        System.out.println("poll() : " + q.poll());

        // ----------------- Remove the front element, WAITS if queue is empty (take()) -----------------
        System.out.println("take() : " + q.take());

        // ----------------- Remove the front element, waits only for the given time (poll(time, unit)) returns null if time is over -----------------
        System.out.println("poll(1, SECONDS) : " + q.poll(1, TimeUnit.SECONDS));
        System.out.println("Queue after remove methods : " + q);

        // ----------------- Remove given element (remove(Object)) removes one occurrence, returns true -----------------
        System.out.println("Remove given element : " + q.remove("Hari"));

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with M : " + q.removeIf(name -> name.startsWith("M")));
        System.out.println("Queue after remove(Object) and removeIf : " + q);

        // ----------------- Iterate elements in queue using iterator() front to rear (weakly consistent) -----------------
        System.out.println("Iterate elements in queue using iterator() : ");
        Iterator<String> it = q.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Remove element while looping using iterator remove() -----------------
        Iterator<String> it1 = q.iterator();
        while(it1.hasNext())
        {
            if(it1.next().equals("Kavi"))
            {
                it1.remove();
            }
        }
        System.out.println("Queue after removing Kavi using iterator remove() : " + q);

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        q.forEach(x -> System.out.println(x));

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if queue changed -----------------
        System.out.println("Keep only common elements with list1 : " + q.retainAll(list1));
        System.out.println("Queue after retainAll : " + q);

        // ================= FULL QUEUE and EMPTY QUEUE (small queue of capacity 3) =================
        BlockingQueue<String> b = new ArrayBlockingQueue<String>(3);
        b.put("A");
        b.put("B");
        b.put("C");
        System.out.println("Queue is now full : " + b + ", remainingCapacity : " + b.remainingCapacity());   // 0

        // ----------------- Queue is full: offer() returns false at once -----------------
        System.out.println("offer(\"D\") on full queue returns : " + b.offer("D"));

        // ----------------- Queue is full: offer with time waits 1 second and returns false -----------------
        System.out.println("offer(\"D\", 1, SECONDS) on full queue returns : " + b.offer("D", 1, TimeUnit.SECONDS));

        // ----------------- Queue is full: add() throws IllegalStateException -----------------
        try
        {
            b.add("D");
        }
        catch(IllegalStateException e)
        {
            System.out.println("add(\"D\") on full queue gives : " + e);
        }

        // ----------------- Take all elements from the full queue -----------------
        System.out.println("take() : " + b.take());                           // A
        System.out.println("poll(1, SECONDS) : " + b.poll(1, TimeUnit.SECONDS));   // B
        System.out.println("remove() : " + b.remove());                       // C
        System.out.println("Queue is now empty : " + b);

        // ----------------- Queue is empty: poll() and peek() return null at once -----------------
        System.out.println("poll() on empty queue : " + b.poll());
        System.out.println("peek() on empty queue : " + b.peek());

        // ----------------- Queue is empty: poll with time waits 1 second and returns null -----------------
        System.out.println("poll(1, SECONDS) on empty queue returns : " + b.poll(1, TimeUnit.SECONDS));

        // ----------------- Queue is empty: remove() and element() throw NoSuchElementException -----------------
        try
        {
            b.remove();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("remove() on empty queue gives : " + e);
        }
        try
        {
            b.element();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("element() on empty queue gives : " + e);
        }

        // ----------------- Move all available elements to another collection (drainTo()) -----------------
        BlockingQueue<String> d = new ArrayBlockingQueue<String>(5);
        d.add("A");
        d.add("B");
        d.add("C");
        d.add("D");
        List<String> out = new ArrayList<String>();
        int moved = d.drainTo(out, 3);
        System.out.println("drainTo(out, 3) moved : " + moved + ", out : " + out + ", queue : " + d);
        moved = d.drainTo(out);
        System.out.println("drainTo(out) moved : " + moved + ", out : " + out + ", queue : " + d);

        // ----------------- Circular array: after take, the freed place is reused by the next put -----------------
        BlockingQueue<String> cq = new ArrayBlockingQueue<String>(5);
        cq.put("A");
        cq.put("B");
        cq.put("C");
        cq.put("D");
        cq.put("E");
        System.out.println("Full queue : " + cq);
        cq.take();
        cq.put("F");
        System.out.println("After take() and put(\"F\") : " + cq);   // [B, C, D, E, F]

        // ----------------- null is NOT allowed in ArrayBlockingQueue -----------------
        try
        {
            b.add(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("add(null) gives : " + e);
        }
        try
        {
            b.put(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("put(null) gives : " + e);
        }
        try
        {
            b.offer(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("offer(null) gives : " + e);
        }

        // ----------------- Iterator is weakly consistent, no ConcurrentModificationException when queue changes while looping -----------------
        BlockingQueue<String> w = new ArrayBlockingQueue<String>(10);
        w.add("A");
        w.add("B");
        w.add("C");
        System.out.println("Adding D while looping (no exception, D may or may not be shown) : ");
        for(String letter : w)
        {
            if(letter.equals("A"))
            {
                w.add("D");
            }
            System.out.println(letter);
        }
        System.out.println("Queue after looping : " + w);

        // ----------------- PRODUCER and CONSUMER using put() and take() (main use of this class) -----------------
        // Capacity is 2, so the producer WAITS in put() when the queue is full, until the consumer takes an element
        BlockingQueue<Integer> shared = new ArrayBlockingQueue<Integer>(2);

        Thread producer = new Thread(() -> {
            try
            {
                for(int i = 1; i <= 5; i++)
                {
                    shared.put(i);
                    System.out.println("Produced " + i);
                }
            }
            catch(InterruptedException e)
            {
                System.out.println("Producer interrupted");
            }
        });

        Thread consumer = new Thread(() -> {
            try
            {
                for(int i = 1; i <= 5; i++)
                {
                    Thread.sleep(300);
                    System.out.println("Consumed " + shared.take());
                }
            }
            catch(InterruptedException e)
            {
                System.out.println("Consumer interrupted");
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        // ----------------- Clear all elements in queue (clear()) -----------------
        q.clear();
        System.out.println("Clear all elements in queue : " + q);
    }
}
