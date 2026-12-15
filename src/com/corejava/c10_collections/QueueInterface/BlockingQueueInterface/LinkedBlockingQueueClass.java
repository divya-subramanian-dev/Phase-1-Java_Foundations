/*
LINKEDBLOCKINGQUEUE:-
-> LinkedBlockingQueue is a THREAD-SAFE and BLOCKING queue. It stores data in LINKED NODES and follows FIFO (First In First Out)
   It can be BOUNDED (with a capacity) or practically UNBOUNDED (default capacity is Integer.MAX_VALUE)
   If the queue is FULL, a thread that wants to add can WAIT. If the queue is EMPTY, a thread that wants to take can WAIT
   Real life example: a counter where the waiting line can be as long as needed (or limited by a rope if we give a capacity).
   If the line is full, a new person waits outside (put waits). If no person is waiting, the staff member waits for the next person (take waits)
-> Blocking means the thread is paused (sleeps) and does not use CPU, until the situation changes (space is free or an element arrives) or the time is over
-> Class hierarchy: LinkedBlockingQueue extends AbstractQueue. It implements BlockingQueue and Serializable
   BlockingQueue extends Queue. Queue extends Collection
   So it is a BlockingQueue directly, and a Queue indirectly
   It is NOT a Deque (no addFirst, pollLast, push, pop) and NOT a List
-> It is available since Java 1.5 (package java.util.concurrent)
-> We create the object with the BlockingQueue reference
   ex: BlockingQueue<String> q = new LinkedBlockingQueue<>();           -> Queue + BlockingQueue methods (put, take, drainTo etc.)
   ex: Queue<String> q = new LinkedBlockingQueue<>();                   -> only Queue methods (put, take, drainTo are hidden)
   ex: LinkedBlockingQueue<String> q = new LinkedBlockingQueue<>();     -> all methods
-> To use the waiting methods (put, take, timed offer and timed poll) we need the BlockingQueue or LinkedBlockingQueue reference
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: BlockingQueue<Integer> q = new LinkedBlockingQueue<Integer>(10);
-> Must import java.util.concurrent.BlockingQueue, java.util.concurrent.LinkedBlockingQueue (and java.util.concurrent.TimeUnit for timed methods)
-> LinkedBlockingQueue has 3 constructors:
   LinkedBlockingQueue()                  -> capacity is Integer.MAX_VALUE (practically unbounded)
   LinkedBlockingQueue(int capacity)      -> bounded queue with the given capacity. Capacity must be more than 0, else IllegalArgumentException
   LinkedBlockingQueue(Collection c)      -> capacity is Integer.MAX_VALUE, copy elements from another collection in the same order
-> The capacity cannot change after creation. If given, the queue never grows beyond it
-> The capacity is OPTIONAL (ArrayBlockingQueue needs it). There is NO fairness option (ArrayBlockingQueue has it)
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
   If a capacity is given, the queue is FULL when the number of elements reaches the capacity

BLOCKINGQUEUE METHODS IN LINKEDBLOCKINGQUEUE:-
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
-> In an UNBOUNDED queue (default constructor), the queue is never full, so add() and offer() always succeed and put() never waits. Only take() can wait (when empty)

-> Other methods:
   remainingCapacity()            -> returns how many more elements can be added without blocking (capacity - size). For the default constructor it is Integer.MAX_VALUE - size
   drainTo(Collection c)          -> removes ALL available elements from the queue and adds them to the given collection. Returns the number of elements moved
   drainTo(Collection c, int max) -> same, but moves at most max elements
   remove(Object)                 -> removes one occurrence of the given element (different from remove() without argument)
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream()
-> No descendingIterator() and no reversed() (not a Deque, not a List)

THREAD SAFETY AND LOCKS (TWO LOCKS):-
-> LinkedBlockingQueue uses TWO ReentrantLocks:
   putLock  -> used by threads that ADD elements (put, offer, add) at the rear
   takeLock -> used by threads that REMOVE elements (take, poll, remove) from the front
   So a producer and a consumer can work at the SAME TIME. Two producers wait for each other, and two consumers wait for each other
   (ArrayBlockingQueue has only one lock, so a producer and a consumer cannot work at the same time)
-> The number of elements is kept in an AtomicInteger (count), so both locks can read and change it safely
-> Each lock has its own condition:
   notFull  (of putLock)  -> threads that called put() or offer(time) wait here when the queue is full
   notEmpty (of takeLock) -> threads that called take() or poll(time) wait here when the queue is empty
-> How waiting works:
   take() on an empty queue: the thread calls notEmpty.await(). While waiting, it RELEASES the takeLock
   When a producer adds an element to an empty queue, it signals notEmpty, the waiting consumer wakes up, takes the lock again and takes the element
   put() on a full queue works the same way with notFull. When a consumer removes an element from a full queue, it signals notFull
-> Operations that need BOTH locks (so they stop all other threads for a short time): contains(), remove(Object), toArray(), toString(), clear()
-> Single operations are atomic. size() is accurate at that moment and takes O(1) (it reads the count)
-> Compound operations are NOT atomic (check then act)
   EX: if (q.remainingCapacity() > 0) q.add(x);   -> another thread may fill the queue between the check and the add, so add() can still throw IllegalStateException
   Better: boolean added = q.offer(x);            -> one atomic operation, returns false if full
-> addAll() on a bounded queue may add some elements and then throw IllegalStateException when the queue becomes full
-> Iterators are WEAKLY CONSISTENT. They never throw ConcurrentModificationException. They may or may not show changes made after the iterator was created. iterator remove() is supported
-> Memory consistency: putting an element in one thread happens-before another thread takes that element

INTERNAL STORAGE:-
-> LinkedBlockingQueue stores data in nodes, not in an array. It is a SINGLY linked list
-> Each node has 2 parts: item (data) and next address. (LinkedBlockingDeque nodes have 3 parts, because they also keep prev)
   Node:  [ item | next ]
-> It keeps head and last references, and count (number of elements). The head is a DUMMY node (its item is null). The first real element is head.next
   EX: BlockingQueue<String> q = new LinkedBlockingQueue<>(5);       capacity = 5
   q.put("A");  q.put("B");  q.put("C");

   head (dummy)                                          last
   [ null | next ] -> [ A | next ] -> [ B | next ] -> [ C | null ]
                        ^ front
   count = 3, capacity = 5

-> put / offer / add: take the putLock, create a new node, link it after the last node, update last, increase count, release the putLock
   If the queue was empty before this add, it also signals notEmpty (using the takeLock) to wake a waiting consumer
-> take / poll / remove: take the takeLock, the first real node (head.next) becomes the new dummy head and its item is returned, decrease count, release the takeLock
   If the queue was full before this remove, it also signals notFull (using the putLock) to wake a waiting producer
-> No shifting of elements happens. Only the references change
-> peek / element: just read the item of head.next. Nothing changes
-> Nodes are created only when elements are added, so memory is not reserved in advance, even for a big capacity (ArrayBlockingQueue creates the whole array at the start)
-> contains(), remove(Object): start from the front and check node by node. That is why they are slow, O(n)
-> Each node is a separate object, so there is more memory per element and more work for the garbage collector than ArrayBlockingQueue

OPERATIONS (time):-
-> add(), offer(), put(), poll(), take(), remove(), peek(), element() -> O(1) (plus the time to get the lock, and the waiting time if the queue is full or empty)
-> size(), isEmpty(), remainingCapacity()                              -> O(1)
-> contains(), remove(Object)                                          -> O(n), and they take both locks
-> drainTo()                                                           -> O(n) for the number of elements moved

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> No listIterator() and no descendingIterator()
-> Weakly consistent iterator, so changing the queue while looping does NOT give ConcurrentModificationException (ArrayDeque and LinkedList give it)
-> toString() takes both locks, so it shows a consistent snapshot of the elements

REAL TIME USES:-
-> PRODUCER and CONSUMER: producers put tasks, consumers take tasks. This is the most common use
-> Thread pool task list: Executors.newFixedThreadPool() and Executors.newSingleThreadExecutor() use an UNBOUNDED LinkedBlockingQueue as the work queue
   (A bounded one can be given to ThreadPoolExecutor for back pressure)
-> Logging or event buffer between threads, where one thread writes and another thread reads
-> Message passing between threads in a pipeline (stage 1 puts, stage 2 takes)
-> Rate control with a bounded queue: when the consumer is slow, the producer is automatically slowed down, because put() waits

ADVANTAGE:-
-> Thread-safe, and threads can WAIT (put, take) without a manual wait / notify loop
-> TWO locks: a producer and a consumer work at the same time, so the throughput is higher than ArrayBlockingQueue when many threads are used
-> Optional capacity: unbounded (default) or bounded
-> Nodes are created when needed, so a big capacity does not waste memory at the start
-> Timed methods (offer and poll with time) avoid waiting forever
-> size() is accurate and O(1)
-> Iterators never throw ConcurrentModificationException

DISADVANTAGE:-
-> The default capacity is Integer.MAX_VALUE, so the queue is practically unbounded. A fast producer and a slow consumer can fill the memory and give OutOfMemoryError (no back pressure). Give a capacity to avoid this
-> More memory per element and more garbage than ArrayBlockingQueue (a node object for every element)
-> No fairness option
-> No null allowed
-> Blocking methods throw InterruptedException, so the code needs try-catch
-> A thread that waits forever (take on an empty queue that no one fills) can hang the program
-> contains(), remove(Object), toArray(), toString() and clear() take both locks and stop producers and consumers for a short time
-> Only one end for adding (rear) and one end for removing (front). For both ends use LinkedBlockingDeque
-> No access by index
-> equals() compares object reference, not elements
-> No clone() and no priority order

NOTE:-
-> Use LinkedBlockingQueue for a producer and consumer when higher throughput is needed. Use ArrayBlockingQueue when a fixed size buffer or fairness is needed
-> Give a capacity when producers can be faster than consumers: new LinkedBlockingQueue<>(1000)
-> Prefer offer / poll with time, so a thread never waits forever. Use put / take only when waiting forever is really the requirement
-> Do not call take() or put() (on a full bounded queue) in a program that has only one thread. It will wait forever, because no one can change the queue
-> Prefer offer() (check the boolean) instead of remainingCapacity() followed by add()
-> Use add() / remove() / element() when a full or empty queue should be treated as an error
-> If we need both ends use LinkedBlockingDeque. If we need priority order with waiting use PriorityBlockingQueue. If we need no waiting and no limit use ConcurrentLinkedQueue
-> Avoid calling size() or contains() in a busy loop. contains() takes both locks
-> To copy it use the constructor with Collection (the copy is unbounded). There is no clone()
*/
package com.corejava.c10_collections.QueueInterface.BlockingQueueInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class LinkedBlockingQueueClass
{
    public static void main(String args[]) throws InterruptedException
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- LinkedBlockingQueue constructors (3) -----------------
        // Use BlockingQueue reference to get Queue + BlockingQueue methods (put, take, drainTo etc.)
        // With Queue reference the blocking methods are hidden. There is no clone() method in this class

        // 1) LinkedBlockingQueue() -> capacity is Integer.MAX_VALUE (practically unbounded)
        BlockingQueue<String> c1 = new LinkedBlockingQueue<String>();
        System.out.println("LinkedBlockingQueue() -> remainingCapacity : " + c1.remainingCapacity());   // 2147483647

        // 2) LinkedBlockingQueue(int capacity) -> bounded queue, capacity must be more than 0
        BlockingQueue<String> c2 = new LinkedBlockingQueue<String>(5);
        System.out.println("LinkedBlockingQueue(5) -> remainingCapacity : " + c2.remainingCapacity());   // 5

        // 3) LinkedBlockingQueue(Collection c) -> capacity is Integer.MAX_VALUE, copy elements in the same order
        BlockingQueue<String> c3 = new LinkedBlockingQueue<String>(list1);
        System.out.println("LinkedBlockingQueue(Collection) : " + c3 + ", remainingCapacity : " + c3.remainingCapacity());   // 2147483644

        try
        {
            new LinkedBlockingQueue<String>(0);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("LinkedBlockingQueue(0) gives : " + e);
        }

        // Main queue (unbounded, default constructor)
        BlockingQueue<String> q = new LinkedBlockingQueue<String>();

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

        // ----------------- Add element at rear, WAITS if queue is full (put()) unbounded queue is never full, so it does not wait -----------------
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

        // ----------------- Checking whether element present in queue (contains()) takes both locks -----------------
        System.out.println("Checking whether element present in queue : " + q.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + q.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) LinkedBlockingQueue does not override equals(), so it compares object reference, not elements -----------------
        BlockingQueue<String> same = new LinkedBlockingQueue<String>(q);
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

        // ----------------- Find how many more elements can be added without blocking (remainingCapacity()) Integer.MAX_VALUE - size for unbounded queue -----------------
        System.out.println("Find remaining capacity : " + q.remainingCapacity());   // 2147483647 - 11 = 2147483636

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

        // ----------------- Copy queue using constructor (no clone() in this class, the copy is unbounded) -----------------
        BlockingQueue<String> copy = new LinkedBlockingQueue<String>(q);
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

        // ----------------- Remove given element (remove(Object)) removes one occurrence, returns true, takes both locks -----------------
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

        // ================= FULL QUEUE and EMPTY QUEUE (bounded queue of capacity 3) =================
        BlockingQueue<String> b = new LinkedBlockingQueue<String>(3);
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
        System.out.println("take() : " + b.take());                               // A
        System.out.println("poll(1, SECONDS) : " + b.poll(1, TimeUnit.SECONDS));   // B
        System.out.println("remove() : " + b.remove());                           // C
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
        BlockingQueue<String> d = new LinkedBlockingQueue<String>();
        d.add("A");
        d.add("B");
        d.add("C");
        d.add("D");
        List<String> out = new ArrayList<String>();
        int moved = d.drainTo(out, 3);
        System.out.println("drainTo(out, 3) moved : " + moved + ", out : " + out + ", queue : " + d);
        moved = d.drainTo(out);
        System.out.println("drainTo(out) moved : " + moved + ", out : " + out + ", queue : " + d);

        // ----------------- null is NOT allowed in LinkedBlockingQueue -----------------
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
        BlockingQueue<String> w = new LinkedBlockingQueue<String>();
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
        // Two locks (putLock and takeLock), so the producer and the consumer can work at the same time
        BlockingQueue<Integer> shared = new LinkedBlockingQueue<Integer>(2);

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

        // ----------------- Clear all elements in queue (clear()) takes both locks -----------------
        q.clear();
        System.out.println("Clear all elements in queue : " + q);
    }
}