/*
ARRAYDEQUE AS DEQUE:-
-> ArrayDeque is a class. When we use it with the Deque interface reference, it can work as a Queue (FIFO), as a Stack (LIFO), and as a double ended queue
   Deque means "Double Ended Queue" (pronounced "deck"). We can add, remove and read at BOTH ends (front and rear)
   Real life example: people standing in a line where a person can join or leave from the front or from the back
-> Class hierarchy: ArrayDeque extends AbstractCollection. It implements Deque, Cloneable and Serializable
   Deque extends Queue, Queue extends Collection. (From Java 21 Deque also extends SequencedCollection)
   So ArrayDeque is a Deque directly, and a Queue indirectly
   ArrayDeque is NOT a List, so it has no index methods
-> It is available since Java 1.6 (package java.util)
-> We create the object with the Deque reference
   ex: Deque<String> dq = new ArrayDeque<>();         -> Queue + Deque + Collection methods
   ex: ArrayDeque<String> dq = new ArrayDeque<>();    -> same methods + clone()
   ex: Queue<String> dq = new ArrayDeque<>();         -> only Queue methods (addFirst, pollLast, push, pop are hidden)
-> The reference decides which methods we can use. The object is always an ArrayDeque
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: Deque<Integer> dq = new ArrayDeque<Integer>();
-> Must import java.util.Deque and java.util.ArrayDeque
-> ArrayDeque has 3 constructors:
   ArrayDeque()                    -> empty deque with default capacity 16
   ArrayDeque(int numElements)     -> empty deque with enough space for the given number of elements
   ArrayDeque(Collection c)        -> copy elements from another collection in the same order
-> We can directly print the object: System.out.println(dq);  The FIRST element in the print is the FRONT (head)
-> It allows duplicate elements
-> It does NOT allow null. add or offer of null gives NullPointerException
   (This is because poll() and peek() methods return null to say "deque is empty")
-> It is not fixed size. The array grows automatically when it is full
-> It is NOT thread-safe (no synchronization). For multi threads use ConcurrentLinkedDeque or LinkedBlockingDeque
-> With the Deque reference there are no index methods: no get(index), set(index, e), add(index, e), indexOf()
   So the stack or queue rule cannot be broken by mistake
-> It does not override equals() and hashCode(). So equals() compares object reference, not elements
   (LinkedList equals() compares elements, ArrayDeque equals() does not)

STRUCTURE (front and rear):-
   addFirst / offerFirst / push                              addLast / offerLast / add / offer
              |                                                         |
              v                                                         v
   FRONT (head) -> [ A ] [ B ] [ C ] [ D ] <- REAR (tail)
              ^                                                         ^
              |                                                         |
   removeFirst / pollFirst / pop / poll / remove()          removeLast / pollLast

DEQUE METHODS IN ARRAYDEQUE:-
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

-> Exceptions: removeFirst(), removeLast(), getFirst(), getLast() throw NoSuchElementException when the deque is empty
-> pollFirst(), pollLast(), peekFirst(), peekLast() return null when the deque is empty
-> addFirst() and addLast() throw NullPointerException for null
-> In ArrayDeque, the add and offer methods always succeed (no capacity limit), so offerFirst() and offerLast() always return true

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
   clone()                       -> copy of the deque. Available only with the ArrayDeque reference
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream() (from Collection)
-> pop() on an empty deque throws NoSuchElementException (Stack class throws EmptyStackException, this is different)

HOW STACK AND QUEUE WORK IN ARRAYDEQUE:-
-> Deque as stack: top is the FIRST position (front).
   push (= addFirst) adds at the FIRST position. pop (= removeFirst) and peek (= peekFirst) work on the FIRST position. Prints [C, B, A]
   The last pushed element comes out first (LIFO)
-> Deque as queue: front is the FIRST position, rear is the LAST position.
   add / offer (= addLast / offerLast) put the element at the LAST position. peek / element / poll / remove work on the FIRST position. Prints [A, B, C]
   The first added element comes out first (FIFO)
-> Only the add method decides FIFO or LIFO. peek(), poll(), pop() and remove() always work on the FIRST position
-> Do not mix push() and add() in the same deque, or the order will confuse you

INTERNAL STORAGE:-
-> ArrayDeque stores data in a normal array inside, but the array is used as a CIRCULAR array with 2 positions: head and tail
   head -> position of the FRONT element
   tail -> position where the next element at the REAR will be placed
-> Default capacity is 16. When the array is full, a bigger array is created, the old elements are copied, and the old array is thrown away (garbage collected)
   (In newer Java versions a small array grows about double, a big array grows about 1.5x)
-> No shifting of elements happens in add or remove at the ends. Only the head or tail position moves
-> Circular means: when head or tail reaches the end of the array, it goes to the other end
   EX (small array of 8 slots only for understanding, real default is 16):
   Deque<String> dq = new ArrayDeque<>();

   Empty:               head = 0, tail = 0
   dq.addLast("B");     Index:  0    1    2    3    4    5    6    7
                               [ B ][ - ][ - ][ - ][ - ][ - ][ - ][ - ]      head = 0, tail = 1

   dq.addFirst("A");    head moves one step BACK from 0, so it goes to the last slot (index 7)
                               [ B ][ - ][ - ][ - ][ - ][ - ][ - ][ A ]      head = 7, tail = 1

   dq.addLast("C");            [ B ][ C ][ - ][ - ][ - ][ - ][ - ][ A ]      head = 7, tail = 2

   Reading from head (7) and moving forward, going around the end: A (7), B (0), C (1)
   So the deque is [A, B, C]

   dq.pollFirst();      A is taken from head, head moves forward to index 0
                               [ B ][ C ][ - ][ - ][ - ][ - ][ - ][ - ]      head = 0, tail = 2
   Now the deque is [B, C]

-> addFirst: element is placed before head and head moves back. O(1)
-> addLast: element is placed at tail and tail moves forward. O(1)
-> removeFirst / pollFirst: element at head is taken and head moves forward. O(1)
-> removeLast / pollLast: tail moves back and that element is taken. O(1)
-> peekFirst / peekLast: just read the head or the last element. Nothing changes
-> contains, remove(Object), removeFirstOccurrence, removeLastOccurrence: start from head (or tail) and check element by element. That is why they are slow, O(n)
-> The elements are stored next to each other in memory, so it is cache friendly. This is why ArrayDeque is faster than LinkedList in real use
-> No extra node objects. No prev and next addresses. So it uses less memory than LinkedList

OPERATIONS (time):-
-> addFirst(), addLast(), offerFirst(), offerLast()                 -> O(1) (amortized, because sometimes the array grows)
-> removeFirst(), removeLast(), pollFirst(), pollLast()             -> O(1)
-> getFirst(), getLast(), peekFirst(), peekLast()                   -> O(1)
-> push(), pop(), add(), offer(), poll(), peek()                    -> O(1)
-> contains(), remove(Object), removeFirstOccurrence(), removeLastOccurrence() -> O(n)

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> descendingIterator() goes from REAR to FRONT
-> No listIterator() (ArrayDeque is not a List)
-> The iterator is fail-fast. Changing the deque while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove() or removeIf()

REAL TIME USES:-
-> Replacement for the Stack class (undo / redo, browser history, bracket checking, expression evaluation)
-> Replacement for LinkedList as a queue (task waiting list, BFS in graphs and trees)
-> DFS (used as a stack)
-> Sliding window problems (max or min in every window)
-> Palindrome check (compare front and rear characters)
-> Task scheduling (add urgent tasks at the front, normal tasks at the rear)

ADVANTAGE:-
-> Add, remove and read at both ends in O(1)
-> Faster than Stack when used as a stack (no synchronization), and faster than LinkedList when used as a queue (as per Java documentation)
-> Less memory than LinkedList (no node objects, no extra addresses)
-> Cache friendly (elements are next to each other in memory)
-> One object works as Queue, Stack and Deque
-> Not fixed size, grows automatically
-> No index methods, so the stack or queue rule cannot be broken by mistake

DISADVANTAGE:-
-> No null allowed
-> No access by index. To read a middle element we must loop
-> contains() and remove(Object) are O(n)
-> Not thread-safe
-> When the array is full, a new array is created and the elements are copied, so that single add takes more time
-> equals() compares object reference, not elements
-> No sorting and no priority order (use PriorityQueue for that)
-> No List methods (get, set, sort, subList, listIterator)

NOTE:-
-> Java documentation recommends ArrayDeque instead of the Stack class for stack work, and instead of LinkedList for queue work (single thread)
   ex: Deque<Integer> stack = new ArrayDeque<>();
       stack.push(10);  stack.pop();  stack.peek();
-> Use LinkedList instead when null elements or List methods (get(index), set(), sort()) are also needed
-> If we know the approximate number of elements, give it in the constructor: new ArrayDeque<>(1000). This avoids growing and copying
-> Prefer offer / poll / peek methods when we do not want exceptions on an empty deque
-> Use add / remove / get methods when an empty deque should be treated as an error
-> Deque<Integer> dq: dq.remove(10) removes the element 10 (Deque has no index methods, so no confusion like LinkedList)
-> To copy a deque with the Deque reference use the constructor: new ArrayDeque<>(dq). clone() needs the ArrayDeque reference
-> If we need priority order, use PriorityQueue. For multi threads use ConcurrentLinkedDeque or LinkedBlockingDeque
*/
package com.corejava.c10_collections.QueueInterface.DequeInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;

public class ArrayDequeClass
{
    public static void main(String args[])
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- ArrayDeque constructors (3) -----------------
        // 1) ArrayDeque() -> empty deque, default capacity 16
        // Use Deque reference to get Queue + Deque methods (clone() is hidden, it needs ArrayDeque reference)
        Deque<String> dq = new ArrayDeque<String>();

        // 2) ArrayDeque(int numElements) -> empty deque with space for the given number of elements
        Deque<String> c2 = new ArrayDeque<String>(20);
        System.out.println("ArrayDeque(20) -> size : " + c2.size());

        // 3) ArrayDeque(Collection c) -> copy elements of another collection in the same order
        Deque<String> c3 = new ArrayDeque<String>(list1);
        System.out.println("ArrayDeque(Collection) : " + c3);

        // ----------------- Add element at rear (add()) returns true -----------------
        System.out.println("add() returns : " + dq.add("Ram"));
        dq.add("Sita");
        dq.add("Arun");
        dq.add("Divya");
        dq.add("Ram");
        dq.add("Kavi");
        System.out.println("Deque elements in dq : " + dq);

        // ----------------- Add element at rear (offer()) returns true -----------------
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

        // ----------------- Check whether 2 objects are equal (equals()) ArrayDeque does not override equals(), so it compares object reference, not elements -----------------
        Deque<String> same = new ArrayDeque<String>(dq);
        System.out.println("Check whether 2 objects are equal (same elements) : " + dq.equals(same));   // false
        System.out.println("Check object equals itself : " + dq.equals(dq));                           // true

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + dq.getClass());

        // ----------------- Find hashcode of deque (hashCode()) based on object reference -----------------
        System.out.println("Find hashcode of deque : " + dq.hashCode());

        // ----------------- Find number of elements in deque (size()) -----------------
        System.out.println("Find number of elements in deque : " + dq.size());

        // ----------------- Check whether deque is empty (isEmpty()) -----------------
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

        // ----------------- Copy deque using constructor (works with Deque reference) -----------------
        Deque<String> copy = new ArrayDeque<String>(dq);
        System.out.println("Copy of deque using constructor : " + copy);

        // ----------------- Copy deque using clone() (works only with ArrayDeque reference, no cast needed) -----------------
        ArrayDeque<String> ad = new ArrayDeque<String>(list1);
        ArrayDeque<String> cl = ad.clone();
        System.out.println("Copy of ArrayDeque using clone() : " + cl);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences -----------------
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

        // ----------------- Iterate elements in deque using iterator() front to rear -----------------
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

        // ----------------- Deque as STACK (push, peek, pop) top is the front -----------------
        Deque<String> s = new ArrayDeque<String>();
        s.push("A");
        s.push("B");
        s.push("C");
        System.out.println("Stack use after push A, B, C : " + s);   // [C, B, A]
        System.out.println("peek() : " + s.peek());                   // C
        System.out.println("pop() : " + s.pop());                     // C
        System.out.println("Stack after pop : " + s);                 // [B, A]

        // ----------------- Deque as QUEUE (add, peek, poll) add at rear, remove from front -----------------
        Deque<String> q = new ArrayDeque<String>();
        q.add("A");
        q.add("B");
        q.add("C");
        System.out.println("Queue use after add A, B, C : " + q);    // [A, B, C]
        System.out.println("peek() : " + q.peek());                   // A
        System.out.println("poll() : " + q.poll());                   // A
        System.out.println("Queue after poll : " + q);                // [B, C]

        // ----------------- poll and peek return null, remove and get throw exception on empty deque -----------------
        Deque<String> empty = new ArrayDeque<String>();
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

        // ----------------- null is NOT allowed in ArrayDeque (but allowed in LinkedList) -----------------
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

        // ----------------- Clear all elements in deque (clear()) -----------------
        dq.clear();
        System.out.println("Clear all elements in deque : " + dq);
    }
}