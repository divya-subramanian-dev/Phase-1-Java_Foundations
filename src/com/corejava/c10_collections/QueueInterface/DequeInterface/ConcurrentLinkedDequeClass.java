/*
CONCURRENTLINKEDDECK (ConcurrentLinkedDeque):-
-> ConcurrentLinkedDeque is a THREAD-SAFE deque. Many threads can add, remove and read at BOTH ends (front and rear) at the same time without any extra synchronization code from us
   Real life example: a common waiting line at a counter where many staff members can add people or take people from the front or the back at the same time
-> It is NON-BLOCKING and LOCK-FREE. No thread is blocked or made to wait. It does not use synchronized or locks. It uses CAS (Compare And Set) operations
-> Class hierarchy: ConcurrentLinkedDeque extends AbstractCollection. It implements Deque and Serializable
   Deque extends Queue, Queue extends Collection. (From Java 21 Deque also extends SequencedCollection)
   So it is a Deque directly, and a Queue indirectly
   It is NOT a List and NOT a BlockingDeque
-> It is available since Java 1.7 (package java.util.concurrent)
-> We create the object with the Deque reference
   ex: Deque<String> dq = new ConcurrentLinkedDeque<>();                 -> Queue + Deque + Collection methods
   ex: ConcurrentLinkedDeque<String> dq = new ConcurrentLinkedDeque<>(); -> same methods + clone is NOT available (no clone() method)
   ex: Queue<String> dq = new ConcurrentLinkedDeque<>();                 -> only Queue methods (addFirst, pollLast, push, pop are hidden)
-> The reference decides which methods we can use. The object is always a ConcurrentLinkedDeque
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: Deque<Integer> dq = new ConcurrentLinkedDeque<Integer>();
-> Must import java.util.Deque and java.util.concurrent.ConcurrentLinkedDeque
-> ConcurrentLinkedDeque has 2 constructors:
   ConcurrentLinkedDeque()                 -> creates an empty deque
   ConcurrentLinkedDeque(Collection c)     -> copy elements from another collection in the same order
-> We can directly print the object: System.out.println(dq);  The FIRST element in the print is the FRONT (head)
-> It allows duplicate elements
-> It does NOT allow null. add or offer of null gives NullPointerException
   (This is because poll() and peek() methods return null to say "deque is empty")
-> It is UNBOUNDED. No capacity limit, so add and offer methods always succeed and offer methods always return true
-> It is not fixed size. It grows with every add (one new node per element)
-> It does not override equals() and hashCode(). So equals() compares object reference, not elements
-> With the Deque reference there are no index methods: no get(index), set(index, e), add(index, e), indexOf()
-> It has NO blocking methods. No put() and no take(). poll() returns null on an empty deque and the thread does not wait
   (For waiting use LinkedBlockingDeque)

STRUCTURE (front and rear):-
   addFirst / offerFirst / push                              addLast / offerLast / add / offer
              |                                                         |
              v                                                         v
   FRONT (head) -> [ A ] <-> [ B ] <-> [ C ] <-> [ D ] <- REAR (tail)
              ^                                                         ^
              |                                                         |
   removeFirst / pollFirst / pop / poll / remove()          removeLast / pollLast

DEQUE METHODS IN CONCURRENTLINKEDDEQUE:-
-> Every operation has 2 forms:
   Form 1 -> throws an exception if the operation fails
   Form 2 -> returns a special value (null or false) if the operation fails

   | Operation        | Form 1 (throws exception)   | Form 2 (returns null / false) |
   | Insert at front  | addFirst(e)                 | offerFirst(e)                 |
   | Insert at rear   | addLast(e)                  | offerLast(e)                  |
   | Remove at front  | removeFirst()               | pollFirst()                   |
   | Remove at rear   | removeLast()                | pollLast()                    |
   | Read at front    | getFirst()                  | peekFirst()                   |
   | Read at rear     | getLast()                   | peekLast()                    |

-> Exceptions: removeFirst(), removeLast(), getFirst(), getLast(), pop(), remove(), element() throw NoSuchElementException when the deque is empty
-> pollFirst(), pollLast(), peekFirst(), peekLast(), poll(), peek() return null when the deque is empty
-> addFirst() and addLast() throw NullPointerException for null
-> There is no capacity limit, so add and offer methods never throw IllegalStateException and offer methods never return false

-> Methods used as QUEUE (FIFO): add at rear, remove from front
   | Queue method | Same as Deque method |
   | add(e)       | addLast(e)           |
   | offer(e)     | offerLast(e)         |
   | remove()     | removeFirst()        |
   | poll()       | pollFirst()          |
   | element()    | getFirst()           |
   | peek()       | peekFirst()          |

-> Methods used as STACK (LIFO): add and remove at the same end (front)
   | Stack method | Same as Deque method |
   | push(e)      | addFirst(e)          |
   | pop()        | removeFirst()        |
   | peek()       | peekFirst()          |

-> Other methods:
   remove(Object)                -> removes the first occurrence of the element, same as removeFirstOccurrence(e)
   removeFirstOccurrence(e)      -> removes the first occurrence of the element (searching from front)
   removeLastOccurrence(e)       -> removes the last occurrence of the element (searching from rear)
   descendingIterator()          -> iterates from REAR to FRONT
   reversed()                    -> reverse order view of the deque (Java 21+)
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream()

THREAD SAFETY (what is safe and what is not):-
-> Single operations like add(), offer(), poll(), peek(), push(), pop(), addFirst(), removeLast() are ATOMIC. They are safe when many threads call them at the same time
-> Memory consistency: adding an element in one thread happens-before another thread removes that element. So the second thread sees the element correctly
-> Bulk operations are NOT atomic: addAll(), removeAll(), retainAll(), containsAll(), equals(), toArray()
   EX: addAll() with 100 elements in one thread: another thread may see only some of them for a short time
-> Compound operations are NOT atomic (check then act). We must handle them ourselves
   EX: if (!dq.isEmpty()) dq.pop();      -> another thread may remove the last element between the check and the pop, so pop() can still throw NoSuchElementException
   Better: String s = dq.poll(); if (s != null) { ... }     -> one atomic operation
-> size() is NOT a constant time operation. It walks through all the nodes, O(n), and the result may be wrong if other threads add or remove at the same time. Avoid calling size() in a loop
   Use isEmpty() to check for empty (it is fast)
-> Iterators are WEAKLY CONSISTENT:
   They never throw ConcurrentModificationException
   They show the elements as they were when the iterator was created, and may or may not show later changes
   They never show the same element twice
   They do not support... (they support remove() normally)

CAS (COMPARE AND SET):-
-> CAS means Compare And Set. It is one atomic CPU instruction. No other thread can enter in the middle of it
-> It takes 3 values: CAS(location, expected value, new value)
   1. Check: does the location still hold the expected value?
   2. If YES -> put the new value there and return true (success)
   3. If NO  -> change nothing and return false (another thread changed it first)
-> A thread whose CAS fails does NOT wait or sleep. It reads the latest value and tries again (retry loop)
   EX: counter value = 5, two threads want to add 1
   Thread 1: CAS(value, expected 5, new 6)  -> SUCCESS
   Thread 2: CAS(value, expected 5, new 6)  -> FAIL (value is 6 now), nothing changed
   Thread 2 reads 6 again: CAS(value, expected 6, new 7) -> SUCCESS. Final value = 7, no update is lost
-> How ConcurrentLinkedDeque uses CAS (add at rear):
   Line is [A, B]. Thread 1 adds X and Thread 2 adds Y at the same time. Last node is B and B.next = null
   Thread 1: CAS(B.next, expected null, new X)  -> SUCCESS, X is linked
   Thread 2: CAS(B.next, expected null, new Y)  -> FAIL (B.next is X now)
   Thread 2 moves to the new last node X and retries: CAS(X.next, expected null, new Y) -> SUCCESS
   Result: [A, B, X, Y]. Both elements are added, none is lost
-> CAS is used to link a new node (addFirst, addLast), to set the item of a node to null (remove), and to unlink the node
-> CAS prevents LOST elements (two threads writing to the same place). It does not prevent DUPLICATES
   If the same value is added twice by two threads, both adds work, because a deque allows duplicates (a logic matter, same with synchronized)
-> Without protection (ArrayDeque), both threads see the same last position and the second write overwrites the first, so one element is lost
-> synchronized vs CAS:
   synchronized -> one thread holds the lock, other threads WAIT (blocked). Deadlock is possible
   CAS          -> no lock, all threads try, the loser RETRIES. No thread is blocked, no deadlock
-> Disadvantage: when many threads clash on the same place, repeated retries use CPU
-> This is why ConcurrentLinkedDeque is called LOCK-FREE and NON-BLOCKING

INTERNAL STORAGE:-
-> ConcurrentLinkedDeque stores data in nodes, not in an array. It is a doubly linked list
-> Each node has 3 parts: previous address, item (data), next address. All three are volatile, so every thread sees the latest value
   Node:  [ prev | item | next ]
-> It keeps 2 references: head and tail. These are only HINTS. They may be a few steps behind the real first or last node. This reduces the number of CAS updates
-> No locks. Every change is done using CAS (Compare And Set):
   "Change this reference to the new value, only if it still has the value I read earlier. If another thread changed it, try again"
-> If 2 threads add at the same end at the same time, one wins the CAS and the other retries. No thread waits on a lock, so one slow thread cannot block the others
   EX: Deque<String> dq = new ConcurrentLinkedDeque<>();
   dq.addLast("B");
   dq.addFirst("A");
   dq.addLast("C");

   null <- [ null | A | next ] <-> [ prev | B | next ] <-> [ prev | C | null ] -> null
             ^ first                                                 ^ last

-> addFirst: a new node is linked before the first node using CAS. No shifting, no resizing
-> addLast: a new node is linked after the last node using CAS. No shifting, no resizing
-> removeFirst / removeLast: the item of the node is set to null using CAS, and then the node is unlinked from the chain. The old node is garbage collected later
-> peekFirst / peekLast: just read the first or last live node. Nothing changes
-> contains, remove(Object), removeFirstOccurrence, removeLastOccurrence: start from the first node (or last node) and check node by node. That is why they are slow, O(n)
-> No default capacity, no growth. Each add creates one new node, so memory is used only for the elements we add (plus the 2 extra addresses per node)

OPERATIONS (time):-
-> addFirst(), addLast(), offerFirst(), offerLast()                 -> O(1) (retries only when threads clash)
-> removeFirst(), removeLast(), pollFirst(), pollLast()             -> O(1)
-> getFirst(), getLast(), peekFirst(), peekLast()                   -> O(1)
-> push(), pop(), add(), offer(), poll(), peek()                    -> O(1)
-> isEmpty()                                                        -> O(1)
-> size()                                                           -> O(n)
-> contains(), remove(Object), removeFirstOccurrence(), removeLastOccurrence() -> O(n)

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> descendingIterator() goes from REAR to FRONT
-> No listIterator() (not a List)
-> Iterator is weakly consistent, so changing the deque while looping (by any thread) does NOT give ConcurrentModificationException
   (ArrayDeque and LinkedList give ConcurrentModificationException in this case)

REAL TIME USES:-
-> Work-stealing: a thread takes tasks from the front of its own deque, and other threads steal tasks from the rear
-> Shared task list or request list used by many threads where waiting is not needed
-> Thread-safe replacement for ArrayDeque or LinkedList when many threads add and remove
-> Undo / redo or history list shared between threads
-> Thread-safe stack (push and pop) without synchronized
-> Logging or event buffers where many threads add and one thread reads

ADVANTAGE:-
-> Thread-safe without locks, so no deadlock and no thread is blocked
-> Add, remove and read at both ends in O(1)
-> Good speed when many threads use it at the same time (no lock waiting)
-> Not fixed size, no capacity limit
-> Iterators never throw ConcurrentModificationException
-> One object works as Queue, Stack and Deque

DISADVANTAGE:-
-> No null allowed
-> No blocking methods. A consumer thread cannot wait for an element (poll() returns null, so it needs a loop or a different class)
-> No capacity limit, so a fast producer can fill the memory (no back pressure)
-> size() is O(n) and may be inaccurate
-> Bulk operations (addAll, removeAll etc.) and compound operations are not atomic
-> More memory than ArrayDeque (2 extra addresses per node and volatile fields)
-> Slower than ArrayDeque when only one thread is used
-> No access by index
-> equals() compares object reference, not elements

NOTE:-
-> Use ConcurrentLinkedDeque when many threads use a deque and we do not need waiting. For a single thread use ArrayDeque (faster)
-> If a thread must WAIT when the deque is empty or full (producer and consumer), use LinkedBlockingDeque. It has put(), take(), and can have a capacity limit
-> If we need only a thread-safe FIFO queue (one end add, other end remove), use ConcurrentLinkedQueue (singly linked, simpler and faster)
-> Do not use Collections.synchronizedList(new LinkedList<>()) just for a deque. ConcurrentLinkedDeque is usually better for many threads
-> Prefer poll / peek (check for null) instead of isEmpty() followed by pop() or remove()
-> To copy it use the constructor: new ConcurrentLinkedDeque<>(dq). There is no clone()
*/
package com.corejava.c10_collections.QueueInterface.DequeInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentLinkedDequeClass
{
    public static void main(String args[]) throws InterruptedException
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- ConcurrentLinkedDeque constructors (only 2) -----------------
        // 1) ConcurrentLinkedDeque() -> empty deque, no capacity limit
        // Use Deque reference to get Queue + Deque methods. There is no clone() method in this class
        Deque<String> dq = new ConcurrentLinkedDeque<String>();

        // 2) ConcurrentLinkedDeque(Collection c) -> copy elements of another collection in the same order
        Deque<String> c2 = new ConcurrentLinkedDeque<String>(list1);
        System.out.println("ConcurrentLinkedDeque(Collection) : " + c2);

        // ----------------- Add element at rear (add()) returns true -----------------
        System.out.println("add() returns : " + dq.add("Ram"));
        dq.add("Sita");
        dq.add("Arun");
        dq.add("Divya");
        dq.add("Ram");
        dq.add("Kavi");
        System.out.println("Deque elements in dq : " + dq);

        // ----------------- Add element at rear (offer()) always returns true, because there is no capacity limit -----------------
        System.out.println("offer() returns : " + dq.offer("Mani"));

        // ----------------- Add all elements of another collection at rear (addAll()) not atomic, other threads may see only some elements for a short time -----------------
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

        // ----------------- Get the front element without removing (peek()) returns null if deque is empty -----------------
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

        // ----------------- Check whether 2 objects are equal (equals()) ConcurrentLinkedDeque does not override equals(), so it compares object reference, not elements -----------------
        Deque<String> same = new ConcurrentLinkedDeque<String>(dq);
        System.out.println("Check whether 2 objects are equal (same elements) : " + dq.equals(same));   // false
        System.out.println("Check object equals itself : " + dq.equals(dq));                           // true

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + dq.getClass());

        // ----------------- Find hashcode of deque (hashCode()) based on object reference -----------------
        System.out.println("Find hashcode of deque : " + dq.hashCode());

        // ----------------- Find number of elements in deque (size()) O(n), walks all nodes, may be wrong if other threads change the deque at the same time -----------------
        System.out.println("Find number of elements in deque : " + dq.size());

        // ----------------- Check whether deque is empty (isEmpty()) fast, use this instead of size() == 0 -----------------
        System.out.println("Check whether deque is empty : " + dq.isEmpty());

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
        Deque<String> copy = new ConcurrentLinkedDeque<String>(dq);
        System.out.println("Copy of deque using constructor : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences, not atomic -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Remove the front element and return it (remove()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("remove() : " + dq.remove());

        // ----------------- Remove the front element and return it (removeFirst()) throws NoSuchElementException if deque is empty -----------------
        System.out.println("removeFirst() : " + dq.removeFirst());

        // ----------------- Remove the front element and return it (poll()) returns null if deque is empty -----------------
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

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if deque changed, not atomic -----------------
        System.out.println("Keep only common elements with list1 : " + dq.retainAll(list1));
        System.out.println("Deque after retainAll : " + dq);

        // ----------------- Deque as STACK (push, peek, pop) top is the front -----------------
        Deque<String> s = new ConcurrentLinkedDeque<String>();
        s.push("A");
        s.push("B");
        s.push("C");
        System.out.println("Stack use after push A, B, C : " + s);   // [C, B, A]
        System.out.println("peek() : " + s.peek());                   // C
        System.out.println("pop() : " + s.pop());                     // C
        System.out.println("Stack after pop : " + s);                 // [B, A]

        // ----------------- Deque as QUEUE (add, peek, poll) add at rear, remove from front -----------------
        Deque<String> q = new ConcurrentLinkedDeque<String>();
        q.add("A");
        q.add("B");
        q.add("C");
        System.out.println("Queue use after add A, B, C : " + q);    // [A, B, C]
        System.out.println("peek() : " + q.peek());                   // A
        System.out.println("poll() : " + q.poll());                   // A
        System.out.println("Queue after poll : " + q);                // [B, C]

        // ----------------- poll and peek return null, remove and get throw exception on empty deque -----------------
        Deque<String> empty = new ConcurrentLinkedDeque<String>();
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

        // ----------------- null is NOT allowed in ConcurrentLinkedDeque -----------------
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
            empty.offerFirst(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("offerFirst(null) gives : " + e);
        }

        // ----------------- Iterator is weakly consistent, no ConcurrentModificationException when deque changes while looping -----------------
        Deque<String> w = new ConcurrentLinkedDeque<String>();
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

        // ----------------- Safe way to take an element in many threads: poll() is one atomic step, check for null -----------------
        String taken = w.poll();
        if(taken != null)
        {
            System.out.println("Safely taken using poll() : " + taken);
        }

        // ----------------- Many threads adding at the same time (thread safety demo) -----------------
        Deque<Integer> shared = new ConcurrentLinkedDeque<Integer>();
        Runnable task = () -> {
            for(int i = 0; i < 1000; i++)
            {
                shared.add(i);
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Size after 2 threads added 1000 elements each (always 2000) : " + shared.size());

        // ----------------- Clear all elements in deque (clear()) -----------------
        dq.clear();
        System.out.println("Clear all elements in deque : " + dq);
    }
}