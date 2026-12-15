/*
LINKEDBLOCKINGDEQUE:-
-> LinkedBlockingDeque is a THREAD-SAFE and BLOCKING deque. Many threads can add, remove and read at BOTH ends (front and rear)
   If the deque is FULL, a thread that wants to add can WAIT. If the deque is EMPTY, a thread that wants to take can WAIT
   Real life example: a counter with a limited number of waiting chairs. If all chairs are full, a new person waits outside (put waits).
   If no person is in the line, the staff member waits for the next person (take waits). Staff can serve from the front or the back
-> Blocking means the thread is paused (sleeps) and does not use CPU, until the situation changes (space is free or an element arrives) or the time is over
-> Class hierarchy: LinkedBlockingDeque extends AbstractQueue. It implements BlockingDeque and Serializable
   BlockingDeque extends BlockingQueue and Deque. BlockingQueue extends Queue. Deque extends Queue. Queue extends Collection
   So it is a BlockingDeque directly, and a Deque, BlockingQueue and Queue indirectly
   It is NOT a List
-> It is available since Java 1.6 (package java.util.concurrent)
-> We create the object with the BlockingDeque or Deque reference
   ex: BlockingDeque<String> dq = new LinkedBlockingDeque<>();       -> Queue + Deque + BlockingQueue + BlockingDeque methods (put, take etc.)
   ex: Deque<String> dq = new LinkedBlockingDeque<>();               -> Queue + Deque methods only (put, take, drainTo are hidden)
   ex: Queue<String> dq = new LinkedBlockingDeque<>();               -> only Queue methods
   ex: LinkedBlockingDeque<String> dq = new LinkedBlockingDeque<>(); -> all methods
-> To use the waiting methods (put, take, timed offer and timed poll) we need the BlockingDeque or LinkedBlockingDeque reference
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: BlockingDeque<Integer> dq = new LinkedBlockingDeque<Integer>();
-> Must import java.util.concurrent.BlockingDeque, java.util.concurrent.LinkedBlockingDeque (and java.util.concurrent.TimeUnit for timed methods)
-> LinkedBlockingDeque has 3 constructors:
   LinkedBlockingDeque()                  -> capacity is Integer.MAX_VALUE (practically unbounded)
   LinkedBlockingDeque(int capacity)      -> bounded deque with the given capacity. Capacity must be more than 0, else IllegalArgumentException
   LinkedBlockingDeque(Collection c)      -> capacity is Integer.MAX_VALUE, copy elements from another collection in the same order
-> We can directly print the object: System.out.println(dq);  The FIRST element in the print is the FRONT (head)
-> It allows duplicate elements
-> It does NOT allow null. put, add or offer of null gives NullPointerException
   (poll() and peek() return null to say "deque is empty", so null elements would confuse)
-> It is OPTIONALLY BOUNDED. With a capacity it can become full. Without a capacity, put never waits and offer always returns true
-> It does not override equals() and hashCode(). So equals() compares object reference, not elements
-> With the BlockingDeque reference there are no index methods: no get(index), set(index, e), add(index, e), indexOf()
-> There is no fairness option. The waiting threads are not guaranteed to get the lock in the order they came

STRUCTURE (front and rear):-
   addFirst / offerFirst / putFirst / push                   addLast / offerLast / putLast / put / add / offer
              |                                                         |
              v                                                         v
   FRONT (head) -> [ A ] <-> [ B ] <-> [ C ] <-> [ D ] <- REAR (tail)
              ^                                                         ^
              |                                                         |
   removeFirst / pollFirst / takeFirst / take / pop / poll  removeLast / pollLast / takeLast

BLOCKINGDEQUE METHODS IN LINKEDBLOCKINGDEQUE:-
-> Every operation has 4 forms (Deque has only 2 forms, BlockingDeque adds 2 more forms)
   Form 1 -> throws an exception if the operation cannot be done now
   Form 2 -> returns a special value (null or false) if the operation cannot be done now
   Form 3 -> BLOCKS (waits as long as needed) until the operation can be done
   Form 4 -> waits only for the given time, then gives up and returns the special value

   | Operation        | Throws exception | Special value  | Blocks (waits)  | Times out                         |
   | Insert at front  | addFirst(e)      | offerFirst(e)  | putFirst(e)     | offerFirst(e, time, unit)         |
   | Insert at rear   | addLast(e)       | offerLast(e)   | putLast(e)      | offerLast(e, time, unit)          |
   | Remove at front  | removeFirst()    | pollFirst()    | takeFirst()     | pollFirst(time, unit)             |
   | Remove at rear   | removeLast()     | pollLast()     | takeLast()      | pollLast(time, unit)              |
   | Read at front    | getFirst()       | peekFirst()    | (not available) | (not available)                   |
   | Read at rear     | getLast()        | peekLast()     | (not available) | (not available)                   |

-> Exceptions:
   addFirst(), addLast(), add(), push() throw IllegalStateException ("Deque full") when the deque is full
   removeFirst(), removeLast(), getFirst(), getLast(), pop(), remove(), element() throw NoSuchElementException when the deque is empty
   addFirst(), addLast(), put and offer methods throw NullPointerException for null
-> Special values: offerFirst(), offerLast(), offer() return false when full. pollFirst(), pollLast(), poll(), peekFirst(), peekLast(), peek() return null when empty
-> Blocking and timed methods throw InterruptedException, so we must use try-catch or throws
   If a waiting thread is interrupted, it stops waiting and gets the InterruptedException
-> Read methods (peek, get, element) never wait

-> Methods used as QUEUE (FIFO): add at rear, remove from front
   | Queue method | Same as Deque method |
   | add(e)       | addLast(e)           |
   | offer(e)     | offerLast(e)         |
   | put(e)       | putLast(e)           |
   | remove()     | removeFirst()        |
   | poll()       | pollFirst()          |
   | take()       | takeFirst()          |
   | element()    | getFirst()           |
   | peek()       | peekFirst()          |
   | offer(e, time, unit) | offerLast(e, time, unit) |
   | poll(time, unit)     | pollFirst(time, unit)    |

-> Methods used as STACK (LIFO): add and remove at the same end (front)
   | Stack method | Same as Deque method |
   | push(e)      | addFirst(e)          |
   | pop()        | removeFirst()        |
   | peek()       | peekFirst()          |
   (To wait in stack use, use putFirst(e) and takeFirst())

-> Other methods:
   remainingCapacity()           -> returns how many more elements can be added without blocking (capacity - size). For unbounded it is Integer.MAX_VALUE
   drainTo(Collection c)         -> removes ALL available elements from the deque and adds them to the given collection. Returns the number of elements moved
   drainTo(Collection c, int max)-> same, but moves at most max elements
   remove(Object)                -> removes the first occurrence of the element, same as removeFirstOccurrence(e)
   removeFirstOccurrence(e)      -> removes the first occurrence of the element (searching from front)
   removeLastOccurrence(e)       -> removes the last occurrence of the element (searching from rear)
   descendingIterator()          -> iterates from REAR to FRONT
   reversed()                    -> reverse order view of the deque (Java 21+)
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream()

THREAD SAFETY AND LOCK:-
-> LinkedBlockingDeque uses ONE ReentrantLock for all operations (add, remove, read, size, contains etc.)
   Only one thread can use the deque at a time. So it is thread-safe, but it is NOT lock-free (ConcurrentLinkedDeque is lock-free)
-> The lock has 2 conditions:
   notEmpty -> threads that called take / poll with time wait here when the deque is empty
   notFull  -> threads that called put / offer with time wait here when the deque is full
-> How waiting works:
   take() on an empty deque: the thread calls notEmpty.await(). While waiting, it RELEASES the lock, so other threads can add elements
   When another thread adds an element, it calls notEmpty.signal(), the waiting thread wakes up, takes the lock again and takes the element
   put() on a full deque works the same way with notFull. When an element is removed, notFull.signal() wakes a waiting putter
-> Single operations are atomic. size() is accurate at that moment and takes O(1) (it keeps a count). Single operations are safe in many threads
-> Compound operations are NOT atomic (check then act)
   EX: if (dq.remainingCapacity() > 0) dq.addLast(x);   -> another thread may fill the deque between the check and the add, so addLast() can still throw IllegalStateException
   Better: boolean added = dq.offerLast(x);              -> one atomic operation, returns false if full
-> addAll() on a bounded deque may add some elements and then throw IllegalStateException if the capacity is exceeded
-> Iterators are WEAKLY CONSISTENT. They never throw ConcurrentModificationException. They may or may not show changes made after the iterator was created. remove() is supported
-> Memory consistency: putting an element in one thread happens-before another thread takes that element

INTERNAL STORAGE:-
-> LinkedBlockingDeque stores data in nodes, not in an array. It is a doubly linked list
-> Each node has 3 parts: item (data), prev address, next address
   Node:  [ prev | item | next ]
-> It keeps first (head) reference, last (tail) reference, count (number of elements), and capacity
-> Nodes are created only when elements are added, so memory is not reserved in advance, even for a big capacity
   EX: BlockingDeque<String> dq = new LinkedBlockingDeque<>(3);     capacity = 3
   dq.putLast("B");
   dq.putFirst("A");
   dq.putLast("C");

   null <- [ null | A | next ] <-> [ prev | B | next ] <-> [ prev | C | null ] -> null
             ^ first                                                 ^ last
   count = 3, capacity = 3  -> the deque is FULL

-> offerLast("D") -> returns false (full). addLast("D") -> throws IllegalStateException. putLast("D") -> the thread WAITS
-> pollFirst() -> removes A, count becomes 2, and a waiting putter is woken up (notFull.signal()). The waiting putLast("D") now adds D at the rear
   null <- [ B ] <-> [ C ] <-> [ D ] -> null
-> addFirst / addLast: take the lock, create a new node, connect it before the first node or after the last node, increase count, signal notEmpty, release the lock
-> removeFirst / removeLast: take the lock, unlink the first or last node, decrease count, signal notFull, release the lock
-> remove(Object), contains(), removeFirstOccurrence(), removeLastOccurrence(): start from the first node (or last node) and check node by node. That is why they are slow, O(n)

OPERATIONS (time):-
-> addFirst(), addLast(), offerFirst(), offerLast(), putFirst(), putLast()   -> O(1) (plus the time to get the lock, and the waiting time if the deque is full)
-> removeFirst(), removeLast(), pollFirst(), pollLast(), takeFirst(), takeLast() -> O(1) (plus lock time and waiting time if the deque is empty)
-> getFirst(), getLast(), peekFirst(), peekLast()                            -> O(1)
-> push(), pop(), add(), offer(), put(), poll(), take(), peek()              -> O(1)
-> size(), isEmpty(), remainingCapacity()                                    -> O(1)
-> contains(), remove(Object), removeFirstOccurrence(), removeLastOccurrence() -> O(n)
-> drainTo()                                                                 -> O(n) for the number of elements moved

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> descendingIterator() goes from REAR to FRONT
-> No listIterator() (not a List)
-> Weakly consistent iterator, so changing the deque while looping does NOT give ConcurrentModificationException (ArrayDeque and LinkedList give it)
-> toString() is taken under the lock, so it shows a consistent snapshot of the elements

REAL TIME USES:-
-> PRODUCER and CONSUMER: producer threads put tasks, consumer threads take tasks. A bounded deque stops fast producers from filling the memory (back pressure)
-> Thread pool task list: worker threads wait with take() when there is no task
-> WORK STEALING: a worker takes tasks from the front of its own deque (takeFirst), and an idle worker steals from the rear of another deque (takeLast)
-> Shared buffer for logging or events, where the writer waits when the buffer is full
-> Bounded history list or undo list shared between threads
-> Rate control: when the consumer is slow, the producer is automatically slowed down because put() waits

ADVANTAGE:-
-> Thread-safe, and threads can WAIT (put, take) without a manual wait / notify loop
-> Can be bounded, so memory use is under control (back pressure)
-> Works at both ends, so it works as Queue, Stack and Deque in many threads
-> Timed methods (offer and poll with time) avoid waiting forever
-> size() is accurate and O(1)
-> Iterators never throw ConcurrentModificationException
-> Nodes are created when needed, so a big capacity does not waste memory

DISADVANTAGE:-
-> No null allowed
-> Uses ONE lock for all operations, so many threads can wait for the lock. It is slower than ConcurrentLinkedDeque when many threads clash, and slower than LinkedBlockingQueue (which has 2 locks)
-> Blocking methods throw InterruptedException, so the code needs try-catch
-> A thread that waits forever (take on an empty deque that no one fills) can hang the program
-> More memory than ArrayDeque or ArrayBlockingQueue (node objects with 2 extra addresses per node)
-> Slower than ArrayDeque when only one thread is used
-> No access by index
-> equals() compares object reference, not elements
-> No fairness option
-> No clone()

NOTE:-
-> Use LinkedBlockingDeque when threads need to WAIT and we need BOTH ends. If only FIFO is needed, LinkedBlockingQueue is simpler and faster (2 locks)
-> If no waiting is needed, use ConcurrentLinkedDeque (lock-free). For a single thread use ArrayDeque (fastest)
-> For a fixed-size array-based blocking queue with a fairness option, use ArrayBlockingQueue
-> Give a capacity when producers can be faster than consumers: new LinkedBlockingDeque<>(100)
-> Prefer offer / poll with time, so a thread never waits forever. Use put / take only when waiting forever is really the requirement
-> Do not call take() or put() in a program that has only one thread. It will wait forever, because no one can change the deque
-> Prefer offer() (check the boolean) instead of remainingCapacity() followed by add()
-> To copy it use the constructor: new LinkedBlockingDeque<>(dq). There is no clone()
-> Stack use: putFirst and takeFirst. Queue use: putLast and takeFirst. Do not mix push() and add() in the same deque, or the order will confuse you
*/
package com.corejava.c10_collections.QueueInterface.DequeInterface.BlockingDequeInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

public class LinkedBlockingDequeClass
{
    public static void main(String args[]) throws InterruptedException
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- LinkedBlockingDeque constructors (3) -----------------
        // 1) LinkedBlockingDeque() -> capacity is Integer.MAX_VALUE (practically unbounded)
        // Use BlockingDeque reference to get Queue + Deque + BlockingDeque methods (put, take, drainTo etc.)
        // With Deque reference the blocking methods are hidden. There is no clone() method in this class
        BlockingDeque<String> dq = new LinkedBlockingDeque<String>();
        System.out.println("LinkedBlockingDeque() -> remainingCapacity : " + dq.remainingCapacity());

        // 2) LinkedBlockingDeque(int capacity) -> bounded deque, capacity must be more than 0
        BlockingDeque<String> c2 = new LinkedBlockingDeque<String>(3);
        System.out.println("LinkedBlockingDeque(3) -> remainingCapacity : " + c2.remainingCapacity());
        try
        {
            new LinkedBlockingDeque<String>(0);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("LinkedBlockingDeque(0) gives : " + e);
        }

        // 3) LinkedBlockingDeque(Collection c) -> capacity is Integer.MAX_VALUE, copy elements in the same order
        BlockingDeque<String> c3 = new LinkedBlockingDeque<String>(list1);
        System.out.println("LinkedBlockingDeque(Collection) : " + c3);

        // ----------------- Add element at rear (add()) returns true, throws IllegalStateException if deque is full -----------------
        System.out.println("add() returns : " + dq.add("Ram"));
        dq.add("Sita");
        dq.add("Arun");
        dq.add("Divya");
        dq.add("Ram");
        dq.add("Kavi");
        System.out.println("Deque elements in dq : " + dq);

        // ----------------- Add element at rear (offer()) returns false if deque is full, no waiting -----------------
        System.out.println("offer() returns : " + dq.offer("Mani"));

        // ----------------- Add all elements of another collection at rear (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        dq.addAll(extra);
        System.out.println("Add all elements of another collection : " + dq);

        // ----------------- Add new element at front (addFirst()) -----------------
        dq.addFirst("Anu");
        System.out.println("Add new element at front : " + dq);

        // ----------------- Add new element at rear (addLast()) -----------------
        dq.addLast("Vijay");
        System.out.println("Add new element at rear : " + dq);

        // ----------------- Add element at front (offerFirst()) returns true -----------------
        System.out.println("offerFirst() returns : " + dq.offerFirst("Raja"));

        // ----------------- Add element at rear (offerLast()) returns true -----------------
        System.out.println("offerLast() returns : " + dq.offerLast("Selvi"));

        // ----------------- Add element at front as stack (push()) -----------------
        dq.push("Bala");
        System.out.println("Add element at front using push() : " + dq);

        // ----------------- Display deque elements using enhanced for loop(one by one) front to rear -----------------
        System.out.println("Deque elements display one by one using enhanced for loop : ");
        for(String name : dq)
        {
            System.out.println(name);
        }

        // ----------------- Get the front element without removing (peek()) returns null if deque is empty, never waits -----------------
        System.out.println("peek() : " + dq.peek());

        // ----------------- Get the front element without removing (peekFirst()) returns null if deque is empty -----------------
        System.out.println("peekFirst() : " + dq.peekFirst());

        // ----------------- Get the rear element without removing (peekLast()) returns null if deque is empty -----------------
        System.out.println("peekLast() : " + dq.peekLast());

        // ----------------- Get the front element without removing (element()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("element() : " + dq.element());

        // ----------------- Get the front element (getFirst()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("getFirst() : " + dq.getFirst());

        // ----------------- Get the rear element (getLast()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("getLast() : " + dq.getLast());

        // ----------------- Checking whether element present in deque (contains()) -----------------
        System.out.println("Checking whether element present in deque : " + dq.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + dq.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) LinkedBlockingDeque does not override equals(), so it compares object reference, not elements -----------------
        BlockingDeque<String> same = new LinkedBlockingDeque<String>(dq);
        System.out.println("Check whether 2 objects are equal (same elements) : " + dq.equals(same));   // false
        System.out.println("Check object equals itself : " + dq.equals(dq));                           // true

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + dq.getClass());

        // ----------------- Find hashcode of deque (hashCode()) based on object reference -----------------
        System.out.println("Find hashcode of deque : " + dq.hashCode());

        // ----------------- Find number of elements in deque (size()) O(1) and accurate -----------------
        System.out.println("Find number of elements in deque : " + dq.size());

        // ----------------- Check whether deque is empty (isEmpty()) -----------------
        System.out.println("Check whether deque is empty : " + dq.isEmpty());

        // ----------------- Find how many more elements can be added without blocking (remainingCapacity()) -----------------
        System.out.println("Find remaining capacity : " + dq.remainingCapacity());   // Integer.MAX_VALUE - size

        // ----------------- Convert deque to String (toString()) -----------------
        System.out.println("Convert deque to String : " + dq.toString());

        // ----------------- Convert deque to Array (toArray()) -----------------
        Object[] arr = dq.toArray();
        System.out.println("Convert deque to Array : " + Arrays.toString(arr));

        // ----------------- Convert deque to String Array (toArray(new String[0])) -----------------
        String[] strArr = dq.toArray(new String[0]);
        System.out.println("Convert deque to String Array : " + Arrays.toString(strArr));

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original deque is not changed
        System.out.println("Names starting with R using stream() : ");
        dq.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Reverse order view of deque (reversed()) - Java 21+ -----------------
        System.out.println("Reverse the elements in deque : " + dq.reversed());

        // ----------------- Iterate in reverse order (descendingIterator()) rear to front -----------------
        System.out.println("Iterate in reverse order using descendingIterator() : ");
        Iterator<String> dit = dq.descendingIterator();
        while(dit.hasNext())
        {
            System.out.println(dit.next());
        }

        // ----------------- Copy deque using constructor (no clone() in this class) -----------------
        BlockingDeque<String> copy = new LinkedBlockingDeque<String>(dq);
        System.out.println("Copy of deque using constructor : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Remove the front element and return it (remove()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("remove() : " + dq.remove());

        // ----------------- Remove the front element and return it (removeFirst()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("removeFirst() : " + dq.removeFirst());

        // ----------------- Remove the front element and return it (poll()) returns null if deque is empty, no waiting -----------------
        System.out.println("poll() : " + dq.poll());

        // ----------------- Remove the front element and return it (pollFirst()) returns null if deque is empty -----------------
        System.out.println("pollFirst() : " + dq.pollFirst());

        // ----------------- Remove the front element as stack (pop()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("pop() : " + dq.pop());

        // ----------------- Remove the rear element and return it (removeLast()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("removeLast() : " + dq.removeLast());

        // ----------------- Remove the rear element and return it (pollLast()) returns null if deque is empty -----------------
        System.out.println("pollLast() : " + dq.pollLast());
        System.out.println("Deque after remove methods : " + dq);

        // ----------------- Remove given element (remove(Object)) removes first occurrence, returns true -----------------
        System.out.println("Remove given element : " + dq.remove("Hari"));

        // ----------------- Remove first occurrence of given element (removeFirstOccurrence()) searching from front -----------------
        dq.addFirst("Ram");
        System.out.println("Deque before removeFirstOccurrence : " + dq);
        System.out.println("removeFirstOccurrence(\"Ram\") : " + dq.removeFirstOccurrence("Ram"));

        // ----------------- Remove last occurrence of given element (removeLastOccurrence()) searching from rear -----------------
        dq.addLast("Ram");
        System.out.println("Deque before removeLastOccurrence : " + dq);
        System.out.println("removeLastOccurrence(\"Ram\") : " + dq.removeLastOccurrence("Ram"));
        System.out.println("Deque after removing occurrences : " + dq);

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with M : " + dq.removeIf(name -> name.startsWith("M")));
        System.out.println("Deque after removeIf : " + dq);

        // ----------------- Iterate elements in deque using iterator() front to rear (weakly consistent) -----------------
        System.out.println("Iterate elements in deque using iterator() : ");
        Iterator<String> it = dq.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Remove element while looping using iterator remove() -----------------
        Iterator<String> it1 = dq.iterator();
        while(it1.hasNext())
        {
            if(it1.next().equals("Kavi"))
            {
                it1.remove();
            }
        }
        System.out.println("Deque after removing Kavi using iterator remove() : " + dq);

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        dq.forEach(x -> System.out.println(x));

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if deque changed -----------------
        System.out.println("Keep only common elements with list1 : " + dq.retainAll(list1));
        System.out.println("Deque after retainAll : " + dq);

        // ================= BLOCKING METHODS (only with BlockingDeque or LinkedBlockingDeque reference) =================
        // Use a small bounded deque of capacity 5 so we can see full and empty situations
        BlockingDeque<String> b = new LinkedBlockingDeque<String>(5);

        // ----------------- Add element at rear, WAITS if deque is full (put() / putLast()) -----------------
        b.put("A");
        System.out.println("After put(\"A\") : " + b);

        // ----------------- Add element at front, WAITS if deque is full (putFirst()) -----------------
        b.putFirst("B");
        System.out.println("After putFirst(\"B\") : " + b);

        // ----------------- Add element at rear, WAITS if deque is full (putLast()) -----------------
        b.putLast("C");
        System.out.println("After putLast(\"C\") : " + b);

        // ----------------- Add element at rear, waits only for the given time (offer(e, time, unit)) returns false if time is over -----------------
        System.out.println("offer(\"D\", 1, SECONDS) returns : " + b.offer("D", 1, TimeUnit.SECONDS));

        // ----------------- Add element at front, waits only for the given time (offerFirst(e, time, unit)) -----------------
        System.out.println("offerFirst(\"E\", 1, SECONDS) returns : " + b.offerFirst("E", 1, TimeUnit.SECONDS));
        System.out.println("Deque is now full : " + b);
        System.out.println("remainingCapacity : " + b.remainingCapacity());   // 0

        // ----------------- Deque is full: offerLast with time waits 1 second and returns false -----------------
        System.out.println("offerLast(\"F\", 1, SECONDS) on full deque returns : " + b.offerLast("F", 1, TimeUnit.SECONDS));

        // ----------------- Deque is full: offer() returns false at once, add() throws IllegalStateException -----------------
        System.out.println("offer(\"G\") on full deque returns : " + b.offer("G"));
        try
        {
            b.add("G");
        }
        catch(IllegalStateException e)
        {
            System.out.println("add(\"G\") on full deque gives : " + e);
        }

        // ----------------- Remove the front element, WAITS if deque is empty (take() / takeFirst()) -----------------
        System.out.println("take() : " + b.take());

        // ----------------- Remove the front element, WAITS if deque is empty (takeFirst()) -----------------
        System.out.println("takeFirst() : " + b.takeFirst());

        // ----------------- Remove the rear element, WAITS if deque is empty (takeLast()) -----------------
        System.out.println("takeLast() : " + b.takeLast());
        System.out.println("Deque after take methods : " + b);

        // ----------------- Remove the front element, waits only for the given time (poll(time, unit)) returns null if time is over -----------------
        System.out.println("poll(1, SECONDS) : " + b.poll(1, TimeUnit.SECONDS));

        // ----------------- Remove the front element, waits only for the given time (pollFirst(time, unit)) -----------------
        System.out.println("pollFirst(1, SECONDS) : " + b.pollFirst(1, TimeUnit.SECONDS));

        // ----------------- Deque is empty: pollLast with time waits 1 second and returns null -----------------
        System.out.println("pollLast(1, SECONDS) on empty deque returns : " + b.pollLast(1, TimeUnit.SECONDS));

        // ----------------- Move all available elements to another collection (drainTo()) -----------------
        BlockingDeque<String> d = new LinkedBlockingDeque<String>();
        d.add("A");
        d.add("B");
        d.add("C");
        d.add("D");
        List<String> out = new ArrayList<String>();
        int moved = d.drainTo(out, 3);
        System.out.println("drainTo(out, 3) moved : " + moved + ", out : " + out + ", deque : " + d);
        moved = d.drainTo(out);
        System.out.println("drainTo(out) moved : " + moved + ", out : " + out + ", deque : " + d);

        // ================= STACK USE, QUEUE USE =================
        // ----------------- Deque as STACK (push, peek, pop) top is the front -----------------
        BlockingDeque<String> s = new LinkedBlockingDeque<String>();
        s.push("A");
        s.push("B");
        s.push("C");
        System.out.println("Stack use after push A, B, C : " + s);   // [C, B, A]
        System.out.println("peek() : " + s.peek());                   // C
        System.out.println("pop() : " + s.pop());                     // C
        System.out.println("Stack after pop : " + s);                 // [B, A]

        // ----------------- Deque as QUEUE (add, peek, poll) add at rear, remove from front -----------------
        BlockingDeque<String> q = new LinkedBlockingDeque<String>();
        q.add("A");
        q.add("B");
        q.add("C");
        System.out.println("Queue use after add A, B, C : " + q);    // [A, B, C]
        System.out.println("peek() : " + q.peek());                   // A
        System.out.println("poll() : " + q.poll());                   // A
        System.out.println("Queue after poll : " + q);                // [B, C]

        // ----------------- poll and peek return null, remove and get throw exception on empty deque -----------------
        BlockingDeque<String> empty = new LinkedBlockingDeque<String>();
        System.out.println("pollFirst() on empty deque : " + empty.pollFirst());
        System.out.println("pollLast() on empty deque : " + empty.pollLast());
        System.out.println("peekFirst() on empty deque : " + empty.peekFirst());
        System.out.println("peekLast() on empty deque : " + empty.peekLast());
        try
        {
            empty.removeFirst();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("removeFirst() on empty deque gives : " + e);
        }
        try
        {
            empty.getLast();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("getLast() on empty deque gives : " + e);
        }
        try
        {
            empty.pop();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("pop() on empty deque gives : " + e);
        }

        // ----------------- null is NOT allowed in LinkedBlockingDeque -----------------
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
            empty.offerFirst(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("offerFirst(null) gives : " + e);
        }

        // ----------------- Iterator is weakly consistent, no ConcurrentModificationException when deque changes while looping -----------------
        BlockingDeque<String> w = new LinkedBlockingDeque<String>();
        w.add("A");
        w.add("B");
        w.add("C");
        System.out.println("Adding D while looping (no exception) : ");
        for(String letter : w)
        {
            if(letter.equals("A"))
            {
                w.add("D");
            }
            System.out.println(letter);
        }
        System.out.println("Deque after looping : " + w);

        // ----------------- PRODUCER and CONSUMER using put() and take() (main use of this class) -----------------
        // Capacity is 2, so the producer WAITS in put() when the deque is full, until the consumer takes an element
        BlockingDeque<Integer> shared = new LinkedBlockingDeque<Integer>(2);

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

        // ----------------- Clear all elements in deque (clear()) -----------------
        dq.clear();
        System.out.println("Clear all elements in deque : " + dq);
    }
}