/*
PRIORITYBLOCKINGQUEUE:-
-> PriorityBlockingQueue is a THREAD-SAFE, BLOCKING and UNBOUNDED queue. Elements are removed based on PRIORITY, not on the insertion order
   It is the thread-safe version of PriorityQueue, with the waiting method take()
   By default the SMALLEST element has the highest priority, so it comes out first (natural order)
   Real life example: a hospital emergency room where many nurses add patients and many doctors take patients. The most serious patient is taken first.
   If no patient is waiting, the doctor waits for the next patient (take waits)
-> It is NOT FIFO. It only looks like a queue because we add with offer / put / add and remove with poll / take / remove
-> It is UNBOUNDED. There is no capacity limit, so the queue is never full. put() and offer() never wait and never fail (until memory ends)
   Only take() (and poll with time) can wait, when the queue is empty
-> Blocking means the thread is paused (sleeps) and does not use CPU, until an element arrives or the time is over
-> Class hierarchy: PriorityBlockingQueue extends AbstractQueue. It implements BlockingQueue and Serializable
   BlockingQueue extends Queue. Queue extends Collection
   So it is a BlockingQueue directly, and a Queue indirectly
   It is NOT a Deque (no addFirst, pollLast, push, pop) and NOT a List
-> It is available since Java 1.5 (package java.util.concurrent)
-> We create the object with the BlockingQueue reference
   ex: BlockingQueue<String> q = new PriorityBlockingQueue<>();             -> Queue + BlockingQueue methods (take, drainTo etc.)
   ex: Queue<String> q = new PriorityBlockingQueue<>();                     -> only Queue methods (take, drainTo are hidden)
   ex: PriorityBlockingQueue<String> q = new PriorityBlockingQueue<>();     -> all methods, including comparator()
-> To use take(), poll with time and drainTo() we need the BlockingQueue or PriorityBlockingQueue reference
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: BlockingQueue<Integer> q = new PriorityBlockingQueue<Integer>();
-> Must import java.util.concurrent.BlockingQueue, java.util.concurrent.PriorityBlockingQueue (and java.util.concurrent.TimeUnit for timed methods)
-> PriorityBlockingQueue has 4 constructors:
   PriorityBlockingQueue()                                    -> initial capacity 11, natural order (smallest first)
   PriorityBlockingQueue(int initialCapacity)                 -> given initial capacity, natural order. Capacity must be 1 or more, else IllegalArgumentException
   PriorityBlockingQueue(int initialCapacity, Comparator c)   -> given initial capacity, our own order
   PriorityBlockingQueue(Collection c)                        -> copy elements from another collection.
                                                                 If it is a SortedSet or a PriorityBlockingQueue, its order is also copied. Otherwise natural order is used
-> The capacity here is only the INITIAL capacity. The queue grows by itself, so the capacity is not a limit (unlike ArrayBlockingQueue)
-> We can directly print the object: System.out.println(q);  BUT the print order is NOT sorted (it shows the heap array order)
-> It allows duplicate elements
-> It does NOT allow null. put, add or offer of null gives NullPointerException
-> Elements must be comparable. Either the class implements Comparable (Integer, String, Double etc. already do),
   or we give a Comparator. Otherwise it gives ClassCastException
-> It does not guarantee any order for elements of EQUAL priority (not stable, not FIFO)
-> No index methods: no get(index), set(index, e), add(index, e), indexOf()
-> No fairness option. No clone() method
-> It does not override equals() and hashCode(). So equals() compares object reference, not elements

STRUCTURE:-
   add / offer / put  (any thread)                                   remove / poll / take  (any thread)
          |                                                                  |
          v                                                                  v
   [ elements stored as a binary heap ]  ------------------>  HEAD = the highest priority element (smallest by default)

BLOCKINGQUEUE METHODS IN PRIORITYBLOCKINGQUEUE:-
-> Every operation has 4 forms
   Form 1 -> throws an exception if the operation cannot be done now
   Form 2 -> returns a special value (null or false) if the operation cannot be done now
   Form 3 -> BLOCKS (waits as long as needed) until the operation can be done
   Form 4 -> waits only for the given time, then gives up and returns the special value

   | Operation          | Throws exception | Special value | Blocks (waits)  | Times out                |
   | Insert             | add(e)           | offer(e)      | put(e)          | offer(e, time, unit)     |
   | Remove head        | remove()         | poll()        | take()          | poll(time, unit)         |
   | Read head          | element()        | peek()        | (not available) | (not available)          |

-> Because the queue is unbounded:
   add(), offer(), put() and offer(e, time, unit) NEVER wait and always succeed (add and offer return true). They throw NullPointerException for null
   offer(e, time, unit) ignores the time. It returns true at once
   So there is no IllegalStateException ("Queue full") in this class
-> Only the remove side can wait:
   remove() and element() throw NoSuchElementException when the queue is empty
   poll() and peek() return null when the queue is empty
   take() WAITS when the queue is empty. poll(time, unit) waits for the given time and then returns null
-> take() and poll(time, unit) throw InterruptedException, so we must use try-catch or throws
   If a waiting thread is interrupted, it stops waiting and gets the InterruptedException
-> peek() and element() never wait

-> Other methods:
   remainingCapacity()            -> always returns Integer.MAX_VALUE (it does not change with size, because there is no limit)
   drainTo(Collection c)          -> removes ALL available elements from the queue and adds them to the given collection IN PRIORITY ORDER. Returns the number of elements moved
   drainTo(Collection c, int max) -> same, but moves at most max elements (the highest priority ones)
   comparator()                   -> returns the Comparator used. Returns null when natural order is used
   remove(Object)                 -> removes one occurrence of the given element (different from remove() without argument)
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream()
-> No descendingIterator() and no reversed() (not a Deque, not a List)

HEAP ORDER AND NATURAL ORDER:-
-> The elements are stored in a normal array arranged as a BINARY HEAP (a complete binary tree stored in an array)
-> By default it is a MIN-HEAP. Every parent is smaller than or equal to its children. So the smallest element is always at index 0 (the head)
-> Only the parent-child rule is kept. The array is NOT fully sorted
   For the element at index i:   parent = (i - 1) / 2,   left child = 2 * i + 1,   right child = 2 * i + 2
-> Natural order: Integer smallest first, String alphabetical (A to Z, capital letters come before small letters), Double smallest first
-> Own order using Comparator (lambda). The element for which compare gives a negative value comes first
   Biggest first:         new PriorityBlockingQueue<>(11, Collections.reverseOrder())
   Biggest first:         new PriorityBlockingQueue<>(11, (a, b) -> b - a)
   Shortest String first: new PriorityBlockingQueue<>(11, (a, b) -> a.length() - b.length())
   By field of own class: new PriorityBlockingQueue<>(11, (a, b) -> Integer.compare(a.priority, b.priority))
-> Own class: either implement Comparable and write compareTo(), or pass a Comparator in the constructor
-> Priority is decided when the element is added. If we change a field inside an object after adding it, the heap does not reorder itself, so the order can go wrong
-> To keep FIFO order for elements of equal priority, add an extra field (like a sequence number from AtomicLong) and compare it after the priority

   EX: add 5, 2, 8, 1 (in this order)
   add(5)  ->  [5]
   add(2)  ->  [5, 2]         2 is smaller than its parent 5, so they swap  ->  [2, 5]
   add(8)  ->  [2, 5, 8]      8 is bigger than its parent 2, no swap
   add(1)  ->  [2, 5, 8, 1]   1 is smaller than its parent 5, swap  ->  [2, 1, 8, 5]
                              1 is smaller than its parent 2, swap  ->  [1, 2, 8, 5]
   Array:  [ 1 ][ 2 ][ 8 ][ 5 ]      System.out.println(q) -> [1, 2, 8, 5]    (heap order, not sorted)
   q.take() -> 1, next take() -> 2, then 5, then 8   (sorted order only when we take one by one)

THREAD SAFETY AND LOCK:-
-> PriorityBlockingQueue uses ONE ReentrantLock for all operations (add, remove, peek, size, contains etc.)
   Only one thread can change the queue at a time. So it is thread-safe, but it is NOT lock-free (ConcurrentLinkedQueue is lock-free)
-> The lock has only ONE condition: notEmpty
   (There is no notFull condition, because the queue is never full)
-> How waiting works:
   take() on an empty queue: the thread calls notEmpty.await(). While waiting, it RELEASES the lock, so other threads can add elements
   When another thread adds an element, it calls notEmpty.signal(), the waiting thread wakes up, takes the lock again and takes the head element
-> Growing: when the array is full, a bigger array is created and the old elements are copied
   The queue does this WITHOUT holding the main lock while the new array is created (it uses a separate spin lock), so other threads can continue to take elements during the growing
   If the array is small (less than 64) it grows to about double (old + old + 2). If it is big it grows by about 50%
   If memory is not enough, OutOfMemoryError comes
-> Single operations are atomic. size() is accurate at that moment and takes O(1)
-> Compound operations are NOT atomic (check then act)
   EX: if (!q.isEmpty()) q.take();   -> another thread may take the last element between the check and the take, so this thread may wait forever
   Better: String s = q.poll(); if (s != null) { ... }     -> one atomic operation
-> Iterators are WEAKLY CONSISTENT. The iterator works on a SNAPSHOT (copy of the array taken when the iterator was created)
   It never throws ConcurrentModificationException. It does not show the changes made after it was created. iterator remove() is supported (it removes the element from the queue)
   The iterator order is the heap order, NOT the priority order
-> Memory consistency: putting an element in one thread happens-before another thread takes that element

INTERNAL STORAGE:-
-> PriorityBlockingQueue stores data in a normal array, arranged as a BINARY HEAP (same as PriorityQueue)
-> It keeps the array (queue), the size, and the comparator (null for natural order)
-> Default initial capacity is 11. It grows automatically (see growing above)
-> add / offer / put: take the lock, place the new element at the LAST position of the heap and move it UP (sift up) until the parent is smaller. This is O(log n)
   If the array is full, it grows first. Then it signals notEmpty to wake a waiting consumer
-> poll / take / remove: take the lock, the HEAD is taken out, the LAST element is moved to the head position and moves DOWN (sift down)
   by swapping with the smaller child until the order is correct. This is O(log n)
   EX: take() on [1, 2, 8, 5]
   take out 1, move last element 5 to the head   ->  [5, 2, 8]
   5 is bigger than its smaller child 2, swap    ->  [2, 5, 8]
   take() returned 1, heap is now [2, 5, 8]
-> peek / element: just read index 0. O(1)
-> contains(), remove(Object): start from index 0 and check element by element. That is why they are slow, O(n)
-> When we take all elements one by one, we get them in SORTED order (this is the idea of heap sort)

OPERATIONS (time):-
-> add() / offer() / put()          -> O(log n) (plus the time to get the lock)
-> poll() / remove() / take()       -> O(log n) (plus the lock time and the waiting time if the queue is empty)
-> peek() / element()               -> O(1)
-> size(), isEmpty(), remainingCapacity() -> O(1)
-> contains(), remove(Object)       -> O(n)
-> drainTo()                        -> O(k log n) for k elements moved

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() and toString() go in the HEAP ARRAY ORDER, which is NOT sorted
   EX: heap [1, 2, 8, 5] -> loop prints 1, 2, 8, 5
-> To get the sorted order, take() or poll() one by one (this removes the elements), or use drainTo() (it moves the elements in priority order)
-> No listIterator() and no descendingIterator()
-> Weakly consistent iterator, so changing the queue while looping does NOT give ConcurrentModificationException

REAL TIME USES:-
-> Task scheduling by priority: many threads submit tasks, worker threads take the most important task first
-> Priority based message or event processing between threads (alerts before normal logs)
-> Job queue in a server (premium user requests before normal requests)
-> ThreadPoolExecutor with a priority work queue (the tasks must be Comparable, see the note below)
-> Dijkstra or A* style work shared by many threads
-> Hospital emergency, support tickets (urgent first) in a multi threaded program

ADVANTAGE:-
-> Thread-safe, and threads can WAIT (take) without a manual wait / notify loop
-> Gives the highest priority element quickly (peek is O(1), take is O(log n)) without sorting the whole data
-> Unbounded and grows automatically
-> We can change the order easily using a Comparator
-> Growing does not block the other threads for long
-> size() is accurate and O(1)
-> Iterators never throw ConcurrentModificationException
-> Array based, so less memory per element than a linked queue (no node objects)

DISADVANTAGE:-
-> Not FIFO. Equal-priority elements may come out in any order
-> Print and loop order is not sorted, which confuses beginners
-> UNBOUNDED, so put() never waits. A fast producer and a slow consumer can fill the memory and give OutOfMemoryError (no back pressure)
-> No capacity limit and no fairness option
-> No null allowed
-> Elements must be Comparable or a Comparator must be given, otherwise ClassCastException
-> Uses ONE lock, so many threads can wait for the lock. It is slower than PriorityQueue when only one thread is used
-> add and take are O(log n), slower than the O(1) of ArrayBlockingQueue and LinkedBlockingQueue
-> contains() and remove(Object) are O(n)
-> Priority is decided when the element is added. Changing the object later does not change its position
-> take() throws InterruptedException, so the code needs try-catch
-> A thread that waits forever (take on an empty queue that no one fills) can hang the program
-> No access by index and no clone()
-> equals() compares object reference, not elements

NOTE:-
-> Use PriorityBlockingQueue when many threads share a queue and the highest priority element must come first, and consumers must wait when the queue is empty
-> For a single thread use PriorityQueue (faster, no lock). For plain FIFO with waiting use LinkedBlockingQueue or ArrayBlockingQueue
-> If we need to LIMIT the size, this class cannot do it (put never waits). Use a bounded queue, or count the elements ourselves
-> Prefer poll(time, unit) so a thread never waits forever. Use take() only when waiting forever is really the requirement
-> Do not call take() in a program that has only one thread and an empty queue. It will wait forever, because no one can add an element
-> If the order of equal-priority elements is important, add a sequence number (AtomicLong) in the Comparator
-> Do not change the priority field of an element after adding it. Remove it and add it again
-> ThreadPoolExecutor with PriorityBlockingQueue: executor.submit() wraps the task in a FutureTask, which is not Comparable, so ClassCastException comes.
   Use execute() with a Runnable that implements Comparable, or use a custom FutureTask
-> To copy it use the constructor with Collection (if the source is a PriorityBlockingQueue or SortedSet, the order is copied). There is no clone()
-> To get the sorted order of all elements without waiting, use drainTo() into a list
*/
package com.corejava.c10_collections.QueueInterface.BlockingQueueInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public class PriorityBlockingQueueClass
{
    public static void main(String args[]) throws InterruptedException
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- PriorityBlockingQueue constructors (4) -----------------
        // The capacity is only the INITIAL capacity. The queue is unbounded and grows by itself
        // Use BlockingQueue reference to get Queue + BlockingQueue methods (take, drainTo etc.)
        // comparator() is available only with PriorityBlockingQueue reference, so we cast. There is no clone() method in this class

        // 1) PriorityBlockingQueue() -> initial capacity 11, natural order (smallest first, A to Z for String)
        BlockingQueue<String> c1 = new PriorityBlockingQueue<String>();
        System.out.println("PriorityBlockingQueue() -> remainingCapacity : " + c1.remainingCapacity());   // 2147483647

        // 2) PriorityBlockingQueue(int initialCapacity) -> given initial capacity, natural order
        BlockingQueue<String> c2 = new PriorityBlockingQueue<String>(20);
        System.out.println("PriorityBlockingQueue(20) -> remainingCapacity : " + c2.remainingCapacity());   // still 2147483647

        // 3) PriorityBlockingQueue(int initialCapacity, Comparator c) -> our own order. Collections.reverseOrder() gives biggest first (Z to A)
        BlockingQueue<String> c3 = new PriorityBlockingQueue<String>(20, Collections.reverseOrder());

        // 4) PriorityBlockingQueue(Collection c) -> copy elements from another collection (natural order)
        BlockingQueue<String> c4 = new PriorityBlockingQueue<String>(list1);
        System.out.println("PriorityBlockingQueue(Collection) : " + c4);

        // 4b) PriorityBlockingQueue(Collection c) with a SortedSet -> the order of the SortedSet is also copied
        SortedSet<String> ss = new TreeSet<String>(list1);
        BlockingQueue<String> c5 = new PriorityBlockingQueue<String>(ss);
        System.out.println("PriorityBlockingQueue(SortedSet) : " + c5);

        try
        {
            new PriorityBlockingQueue<String>(0);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("PriorityBlockingQueue(0) gives : " + e);
        }

        // Main queue (natural order)
        BlockingQueue<String> q = new PriorityBlockingQueue<String>();

        // ----------------- Add element (add()) returns true, never throws IllegalStateException because the queue is never full -----------------
        System.out.println("add() returns : " + q.add("Ram"));
        q.add("Sita");
        q.add("Arun");
        q.add("Divya");
        q.add("Ram");
        q.add("Kavi");
        System.out.println("Queue elements in heap order (not sorted) : " + q);   // [Arun, Divya, Kavi, Sita, Ram, Ram]

        // ----------------- Add element (offer()) always returns true -----------------
        System.out.println("offer() returns : " + q.offer("Mani"));

        // ----------------- Add all elements of another collection (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        q.addAll(extra);
        System.out.println("Add all elements of another collection : " + q);

        // ----------------- Add element, WAITS if queue is full (put()) the queue is never full, so it never waits -----------------
        q.put("Anu");
        System.out.println("After put(\"Anu\") : " + q);

        // ----------------- Add element with time (offer(e, time, unit)) the time is ignored, it returns true at once -----------------
        System.out.println("offer(\"Vijay\", 1, SECONDS) returns : " + q.offer("Vijay", 1, TimeUnit.SECONDS));
        System.out.println("Queue after all adds (heap order) : " + q);

        // ----------------- Display queue elements using enhanced for loop(one by one) in heap order, NOT sorted -----------------
        System.out.println("Queue elements display one by one using enhanced for loop : ");
        for(String name : q)
        {
            System.out.println(name);
        }

        // ----------------- Get the head element (highest priority) without removing (peek()) returns null if queue is empty, never waits -----------------
        System.out.println("peek() : " + q.peek());   // Anu

        // ----------------- Get the head element without removing (element()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("element() : " + q.element());   // Anu

        // ----------------- Checking whether element present in queue (contains()) -----------------
        System.out.println("Checking whether element present in queue : " + q.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + q.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) PriorityBlockingQueue does not override equals(), so it compares object reference, not elements -----------------
        BlockingQueue<String> same = new PriorityBlockingQueue<String>(q);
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

        // ----------------- Find remaining capacity (remainingCapacity()) always Integer.MAX_VALUE, it does not change with size -----------------
        System.out.println("Find remaining capacity : " + q.remainingCapacity());   // 2147483647

        // ----------------- Find which comparator is used (comparator()) only in PriorityBlockingQueue class, so cast the BlockingQueue reference -----------------
        System.out.println("Comparator of q (null means natural order) : " + ((PriorityBlockingQueue<String>)q).comparator());
        System.out.println("Is comparator given for c3 : " + (((PriorityBlockingQueue<String>)c3).comparator() != null));

        // ----------------- Convert queue to String (toString()) heap order -----------------
        System.out.println("Convert queue to String : " + q.toString());

        // ----------------- Convert queue to Array (toArray()) heap order -----------------
        Object[] arr = q.toArray();
        System.out.println("Convert queue to Array : " + Arrays.toString(arr));

        // ----------------- Convert queue to String Array (toArray(new String[0])) -----------------
        String[] strArr = q.toArray(new String[0]);
        System.out.println("Convert queue to String Array : " + Arrays.toString(strArr));

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original queue is not changed
        System.out.println("Names starting with R using stream() : ");
        q.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Get SORTED order by take() one by one (use a copy, because take() removes elements) -----------------
        BlockingQueue<String> tmp = new PriorityBlockingQueue<String>(q);
        System.out.println("Sorted order (priority order) using take() one by one : ");
        while(!tmp.isEmpty())
        {
            System.out.println(tmp.take());
        }

        // ----------------- Copy queue using constructor (no clone() in this class) -----------------
        BlockingQueue<String> copy = new PriorityBlockingQueue<String>(q);
        System.out.println("Copy of queue using constructor : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Remove the head element and return it (remove()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("remove() : " + q.remove());   // Anu

        // ----------------- Remove the head element and return it (poll()) returns null if queue is empty, no waiting -----------------
        System.out.println("poll() : " + q.poll());       // Arun

        // ----------------- Remove the head element, WAITS if queue is empty (take()) -----------------
        System.out.println("take() : " + q.take());       // Divya

        // ----------------- Remove the head element, waits only for the given time (poll(time, unit)) returns null if time is over -----------------
        System.out.println("poll(1, SECONDS) : " + q.poll(1, TimeUnit.SECONDS));   // Hari
        System.out.println("Queue after remove methods : " + q);

        // ----------------- Remove given element (remove(Object)) removes one occurrence, returns true -----------------
        System.out.println("Remove given element : " + q.remove("Ram"));

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with M : " + q.removeIf(name -> name.startsWith("M")));
        System.out.println("Queue after remove(Object) and removeIf : " + q);

        // ----------------- Iterate elements in queue using iterator() heap order (works on a snapshot) -----------------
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

        // ================= OWN ORDER USING COMPARATOR =================
        // ----------------- Biggest first using Collections.reverseOrder() -----------------
        BlockingQueue<String> rev = new PriorityBlockingQueue<String>(11, Collections.reverseOrder());
        rev.add("Ram");
        rev.add("Sita");
        rev.add("Arun");
        rev.add("Divya");
        System.out.println("Biggest first using reverseOrder() with take() : ");
        while(!rev.isEmpty())
        {
            System.out.println(rev.take());   // Sita, Ram, Divya, Arun
        }

        // ----------------- Own order using Comparator (shortest name first) -----------------
        Comparator<String> byLength = (a, b) -> a.length() - b.length();
        BlockingQueue<String> byLen = new PriorityBlockingQueue<String>(11, byLength);
        byLen.add("Divya");
        byLen.add("Meenakshi");
        byLen.add("Ram");
        byLen.add("Sita");
        System.out.println("Shortest name first using Comparator with take() : ");
        while(!byLen.isEmpty())
        {
            System.out.println(byLen.take());   // Ram, Sita, Divya, Meenakshi
        }

        // ----------------- Move all available elements to another collection IN PRIORITY ORDER (drainTo()) -----------------
        BlockingQueue<String> d = new PriorityBlockingQueue<String>();
        d.add("Sita");
        d.add("Ram");
        d.add("Divya");
        d.add("Arun");
        List<String> out = new ArrayList<String>();
        int moved = d.drainTo(out, 3);
        System.out.println("drainTo(out, 3) moved : " + moved + ", out : " + out + ", queue : " + d);   // [Arun, Divya, Ram], [Sita]
        moved = d.drainTo(out);
        System.out.println("drainTo(out) moved : " + moved + ", out : " + out + ", queue : " + d);

        // ================= EMPTY QUEUE =================
        BlockingQueue<String> empty = new PriorityBlockingQueue<String>();

        // ----------------- Queue is empty: poll() and peek() return null at once -----------------
        System.out.println("poll() on empty queue : " + empty.poll());
        System.out.println("peek() on empty queue : " + empty.peek());

        // ----------------- Queue is empty: poll with time waits 1 second and returns null -----------------
        System.out.println("poll(1, SECONDS) on empty queue returns : " + empty.poll(1, TimeUnit.SECONDS));

        // ----------------- Queue is empty: remove() and element() throw NoSuchElementException -----------------
        try
        {
            empty.remove();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("remove() on empty queue gives : " + e);
        }
        try
        {
            empty.element();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("element() on empty queue gives : " + e);
        }

        // ----------------- null is NOT allowed in PriorityBlockingQueue -----------------
        try
        {
            empty.add(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("add(null) gives : " + e);
        }
        try
        {
            empty.put(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("put(null) gives : " + e);
        }
        try
        {
            empty.offer(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("offer(null) gives : " + e);
        }

        // ----------------- Elements must be Comparable (or give a Comparator), otherwise ClassCastException -----------------
        BlockingQueue<Object> notComparable = new PriorityBlockingQueue<Object>();
        try
        {
            notComparable.add(new Object());
        }
        catch(ClassCastException e)
        {
            System.out.println("add(new Object()) gives ClassCastException (Object is not Comparable)");
        }

        // ----------------- Iterator works on a SNAPSHOT, no ConcurrentModificationException and later changes are not shown -----------------
        BlockingQueue<String> w = new PriorityBlockingQueue<String>();
        w.add("A");
        w.add("B");
        w.add("C");
        System.out.println("Adding D while looping (no exception, D is not shown) : ");
        for(String letter : w)
        {
            if(letter.equals("A"))
            {
                w.add("D");
            }
            System.out.println(letter);
        }
        System.out.println("Queue after looping : " + w);

        // ----------------- take() WAITS when queue is empty, then the highest priority element is taken first -----------------
        BlockingQueue<Integer> shared = new PriorityBlockingQueue<Integer>();

        Thread waiter = new Thread(() -> {
            try
            {
                System.out.println("Waiter is waiting in take()...");
                System.out.println("Waiter got : " + shared.take());
            }
            catch(InterruptedException e)
            {
                System.out.println("Waiter interrupted");
            }
        });

        waiter.start();
        Thread.sleep(500);
        shared.put(30);      // the waiting thread wakes up and takes 30
        waiter.join();

        shared.put(10);
        shared.put(40);
        shared.put(20);
        System.out.println("Taking in priority order (smallest first) : ");
        while(!shared.isEmpty())
        {
            System.out.println(shared.take());   // 10, 20, 40
        }

        // ----------------- Clear all elements in queue (clear()) -----------------
        q.clear();
        System.out.println("Clear all elements in queue : " + q);
    }
}