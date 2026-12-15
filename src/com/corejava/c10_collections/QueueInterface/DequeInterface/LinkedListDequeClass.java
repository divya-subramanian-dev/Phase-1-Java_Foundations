/*
LINKEDLIST AS DEQUE:-
-> LinkedList is a class. When we use it with the Deque interface reference, it can work as a Queue (FIFO), as a Stack (LIFO), and as a double ended queue
   Deque means "Double Ended Queue" (pronounced "deck"). We can add, remove and read at BOTH ends (front and rear)
   Real life example: people standing in a line where a person can join or leave from the front or from the back
-> Class hierarchy: LinkedList extends AbstractSequentialList. It implements List, Deque, Cloneable and Serializable
   Deque extends Queue, Queue extends Collection. (From Java 21 Deque also extends SequencedCollection)
   So LinkedList is a Deque directly, and a Queue indirectly
-> We create the object with the Deque reference
   ex: Deque<String> dq = new LinkedList<>();         -> Queue + Deque + Collection methods
   ex: LinkedList<String> dq = new LinkedList<>();    -> Queue + Deque + List + own methods (get(index), set(), clone() etc.)
   ex: Queue<String> dq = new LinkedList<>();         -> only Queue methods (addFirst, pollLast, push, pop are hidden)
-> The reference decides which methods we can use. The object is always a LinkedList
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: Deque<Integer> dq = new LinkedList<Integer>();
-> Must import java.util.Deque and java.util.LinkedList
-> LinkedList has 2 constructors:
   LinkedList()                  -> creates an empty list. No capacity, no resizing
   LinkedList(Collection c)      -> copy elements from another collection in the same order
-> We can directly print the object: System.out.println(dq);  The FIRST element in the print is the FRONT (head)
-> It allows duplicate elements
-> It allows null elements (ArrayDeque does not). But avoid null, because poll and peek methods return null to say "deque is empty"
-> It is not fixed size and it has no capacity limit, so add and offer methods always return true
-> It is NOT thread-safe. For multi threads use ConcurrentLinkedDeque or LinkedBlockingDeque
-> With the Deque reference there are no index methods: no get(index), set(index, e), add(index, e), indexOf()
   They are available only when the reference is LinkedList or List

STRUCTURE (front and rear):-
   addFirst / offerFirst / push                              addLast / offerLast / add / offer
              |                                                         |
              v                                                         v
   FRONT (head) -> [ A ] <-> [ B ] <-> [ C ] <-> [ D ] <- REAR (tail)
              ^                                                         ^
              |                                                         |
   removeFirst / pollFirst / pop / poll / remove()          removeLast / pollLast

DEQUE METHODS IN LINKEDLIST:-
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
-> In LinkedList, addFirst(), addLast(), offerFirst() and offerLast() always succeed, because there is no capacity limit
   (offerFirst and offerLast always return true)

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
   contains(e), size(), isEmpty(), clear(), addAll(), removeAll(), retainAll(), removeIf(), toArray(), iterator(), forEach(), stream() (from Collection)
-> pop() on an empty deque throws NoSuchElementException (Stack class throws EmptyStackException, this is different)

HOW STACK AND QUEUE WORK IN LINKEDLIST DEQUE:-
-> Deque as stack: top is the FIRST node (head).
   push (= addFirst) adds at the FIRST node. pop (= removeFirst) and peek (= peekFirst) work on the FIRST node. Prints [C, B, A]
   The last pushed element comes out first (LIFO)
-> Deque as queue: front is the FIRST node (head), rear is the LAST node (tail).
   add / offer (= addLast / offerLast) put the element at the LAST node. peek / element / poll / remove work on the FIRST node. Prints [A, B, C]
   The first added element comes out first (FIFO)
-> Only the add method decides FIFO or LIFO. peek(), poll(), pop() and remove() always work on the FIRST node
-> Do not mix push() and add() in the same deque, or the order will confuse you

INTERNAL STORAGE:-
-> LinkedList stores data in nodes, not in an array. It is a doubly linked list
-> Each node has 3 parts: previous address, data, next address
   Node:  [ prev | data | next ]
-> LinkedList keeps 3 things: first (head) reference, last (tail) reference, and size
   EX: Deque<String> dq = new LinkedList<>();
   dq.addLast("B");
   dq.addFirst("A");
   dq.addLast("C");

   null <- [ null | A | next ] <-> [ prev | B | next ] <-> [ prev | C | null ] -> null
             ^ first (head)                                          ^ last (tail)

-> addFirst: create a new node, connect it before the first node, and update the first reference. No shifting
   dq.addFirst("Z");
   null <- [ Z ] <-> [ A ] <-> [ B ] <-> [ C ] -> null
             ^ first                         ^ last

-> addLast: create a new node, connect it after the last node, and update the last reference. No resizing, no copying
-> removeFirst: take the first node, make the second node the new first node, and the old node is thrown away (garbage collected)
-> removeLast: take the last node, make the previous node the new last node. This is O(1) because every node has a prev address
-> peekFirst / peekLast: just read the first or last node. Nothing changes
-> removeFirstOccurrence, removeLastOccurrence, contains, remove(Object): start from the first node (or last node) and check node by node. That is why they are slow, O(n)
-> No default capacity, no growth. Each add creates one new node, so memory is used only for the elements we add (plus 2 extra addresses per node)

OPERATIONS (time):-
-> addFirst(), addLast(), offerFirst(), offerLast()                 -> O(1)
-> removeFirst(), removeLast(), pollFirst(), pollLast()             -> O(1)
-> getFirst(), getLast(), peekFirst(), peekLast()                   -> O(1)
-> push(), pop(), add(), offer(), poll(), peek()                    -> O(1)
-> contains(), remove(Object), removeFirstOccurrence(), removeLastOccurrence() -> O(n)
-> get(index)                                                       -> O(n) (only with LinkedList or List reference)

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() go from FRONT to REAR
-> descendingIterator() goes from REAR to FRONT
-> listIterator() is not available with the Deque reference (available with LinkedList or List reference)
-> The iterator is fail-fast. Changing the deque while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove() or removeIf()

REAL TIME USES:-
-> Undo / Redo in editors
-> Browser history (back and forward)
-> Palindrome check (compare front and rear characters)
-> Task scheduling (add urgent tasks at the front, normal tasks at the rear)
-> BFS (used as a queue) and DFS (used as a stack)
-> Sliding window problems (but ArrayDeque is usually preferred)
-> Use it when we need a deque and also null values or List methods in the same object

ADVANTAGE:-
-> Add, remove and read at both ends in O(1), with no shifting and no resizing
-> One object works as Queue, Stack, Deque and List (by changing the reference)
-> Allows null elements
-> Not fixed size, no capacity limit
-> With the Deque reference no index methods are shown, so the stack or queue rule cannot be broken by mistake

DISADVANTAGE:-
-> More memory than ArrayDeque, because each node stores 2 extra addresses
-> Slower than ArrayDeque in real use, because nodes are spread in memory (not cache friendly) and every add creates a new node
-> contains() and remove(Object) are O(n)
-> get(index) is O(n), because it walks node by node
-> Not thread-safe
-> If null is stored, poll() and peek() returning null becomes confusing (empty deque or null element?)

NOTE:-
-> For normal stack, queue or deque work in single thread, ArrayDeque is better and faster. Use LinkedList when null or List methods are also needed
-> Prefer offer / poll / peek methods when we do not want exceptions on an empty deque
-> Use add / remove / get methods when an empty deque should be treated as an error
-> Deque<Integer> dq: dq.remove(10) calls remove(Object) and removes the element 10 (Deque has no index methods)
   LinkedList<Integer> ll: ll.remove(10) calls remove(int index) and removes the element at index 10
   To remove the element 10 from a LinkedList reference use ll.remove(Integer.valueOf(10))
-> If we need priority order, use PriorityQueue. For multi threads use ConcurrentLinkedDeque or LinkedBlockingDeque
*/
package com.corejava.c10_collections.QueueInterface.DequeInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;

public class LinkedListDequeClass
{
    public static void main(String args[])
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- LinkedList constructors (only 2) -----------------
        // 1) LinkedList() -> empty list, no capacity, no resizing
        // Use Deque reference to get Queue + Deque methods (get(index), set(), sort(), clone() are hidden)
        Deque<String> dq = new LinkedList<String>();

        // 2) LinkedList(Collection c) -> copy elements of another collection in the same order
        Deque<String> c2 = new LinkedList<String>(list1);
        System.out.println("LinkedList(Collection) : " + c2);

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

        // ----------------- Check whether 2 objects are equal (equals()) LinkedList compares elements and order with any List -----------------
        Deque<String> same = new LinkedList<String>(dq);
        System.out.println("Check whether 2 objects are equal (same elements) : " + dq.equals(same));   // true
        System.out.println("Check dq equals list1 (different elements) : " + dq.equals(list1));         // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + dq.getClass());

        // ----------------- Find hashcode of deque (hashCode()) -----------------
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

        // ----------------- Copy deque (no clone() with Deque reference, use constructor) -----------------
        Deque<String> copy = new LinkedList<String>(dq);
        System.out.println("Copy of deque using constructor : " + copy);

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
        Deque<String> s = new LinkedList<String>();
        s.push("A");
        s.push("B");
        s.push("C");
        System.out.println("Stack use after push A, B, C : " + s);   // [C, B, A]
        System.out.println("peek() : " + s.peek());                   // C
        System.out.println("pop() : " + s.pop());                     // C
        System.out.println("Stack after pop : " + s);                 // [B, A]

        // ----------------- Deque as QUEUE (add, peek, poll) add at rear, remove from front -----------------
        Deque<String> q = new LinkedList<String>();
        q.add("A");
        q.add("B");
        q.add("C");
        System.out.println("Queue use after add A, B, C : " + q);    // [A, B, C]
        System.out.println("peek() : " + q.peek());                   // A
        System.out.println("poll() : " + q.poll());                   // A
        System.out.println("Queue after poll : " + q);                // [B, C]

        // ----------------- poll and peek return null, remove and get throw exception on empty deque -----------------
        Deque<String> empty = new LinkedList<String>();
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

        // ----------------- null is allowed in LinkedList (but not in ArrayDeque) -----------------
        empty.add(null);
        System.out.println("Deque with null element, size : " + empty.size());
        System.out.println("poll() gives null element : " + empty.poll());
        System.out.println("poll() gives null for empty deque : " + empty.poll());

        // ----------------- Clear all elements in deque (clear()) -----------------
        dq.clear();
        System.out.println("Clear all elements in deque : " + dq);
    }
}