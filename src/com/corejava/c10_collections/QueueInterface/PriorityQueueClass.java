/*
PRIORITYQUEUE:-
-> PriorityQueue is a class that implements the Queue interface. Elements are removed based on PRIORITY, not on the insertion order
-> By default the SMALLEST element has the highest priority, so it comes out first (natural order)
   Real life example: hospital emergency room. The most serious patient is treated first, not the patient who came first
-> It is NOT FIFO. It only looks like a queue because we add with offer/add and remove with poll/remove
-> Class hierarchy: PriorityQueue extends AbstractQueue, AbstractQueue implements Queue, Queue extends Collection
   It also implements Serializable
   So all Queue and Collection methods work in PriorityQueue
-> It is available since Java 1.5 (package java.util)
-> We create the object with Queue or PriorityQueue reference
   ex: Queue<Integer> pq = new PriorityQueue<>();            -> Queue methods only
   ex: PriorityQueue<Integer> pq = new PriorityQueue<>();    -> Queue methods + comparator() method
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: PriorityQueue<String> pq = new PriorityQueue<String>();
-> Must import java.util.PriorityQueue (and java.util.Queue, java.util.Comparator, java.util.Collections if used)
-> PriorityQueue has 7 constructors:
   PriorityQueue()                                  -> default capacity 11, natural order (smallest first)
   PriorityQueue(int initialCapacity)               -> given capacity, natural order
   PriorityQueue(Comparator c)                      -> default capacity 11, our own order
   PriorityQueue(int initialCapacity, Comparator c) -> given capacity, our own order
   PriorityQueue(Collection c)                      -> copy elements from another collection
   PriorityQueue(PriorityQueue pq)                  -> copy elements and the order of another PriorityQueue
   PriorityQueue(SortedSet ss)                      -> copy elements and the order of a SortedSet
-> We can directly print the object: System.out.println(pq);  BUT the print order is NOT sorted (it shows the heap array order)
-> It allows duplicate elements
-> It does NOT allow null (gives NullPointerException)
-> Elements must be comparable. Either the class implements Comparable (Integer, String, Double etc. already do),
   or we give a Comparator. Otherwise it gives ClassCastException
-> No index methods: no get(index), set(index, e), add(index, e), indexOf()
-> It is NOT thread-safe. For multi threads use PriorityBlockingQueue
-> It does not give any guarantee for the order of equal-priority elements (not stable)

PRIORITYQUEUE METHODS:-
-> Queue methods (every operation has 2 forms)
   | Operation          | Form 1 (throws exception) | Form 2 (returns null / false) |
   | Insert             | add(e)                    | offer(e)                      |
   | Remove top element | remove()                  | poll()                        |
   | Read top element   | element()                 | peek()                        |

   add(e) / offer(e)  -> adds the element at the correct heap position. Both return true (PriorityQueue is not capacity limited)
   remove() / poll()  -> removes and returns the HEAD (highest priority). remove() throws NoSuchElementException, poll() returns null if empty
   element() / peek() -> returns the HEAD without removing. element() throws NoSuchElementException, peek() returns null if empty
-> Other methods:
   remove(Object)     -> removes one occurrence of the given element. Returns true if removed
   contains(e)        -> checks whether the element is present (O(n))
   size(), isEmpty(), clear()
   addAll(), removeAll(), retainAll(), removeIf()
   iterator(), forEach(), stream(), toArray()
   comparator()       -> returns the Comparator used. Returns null when natural order is used
   (Head means the element that will come out next)

INTERNAL STORAGE (BINARY HEAP):-
-> PriorityQueue stores data in a normal array, arranged as a BINARY HEAP (a complete binary tree stored in an array)
-> By default it is a MIN-HEAP. Every parent is smaller than or equal to its children. So the smallest element is always at index 0 (the head)
-> For the element at index i:
   parent        -> (i - 1) / 2
   left child    -> 2 * i + 1
   right child   -> 2 * i + 2
-> Only the parent-child rule is kept. The array is NOT fully sorted
   EX: add 5, 2, 8, 1 (in this order)

   add(5)  ->  [5]
   add(2)  ->  [5, 2]         2 is smaller than its parent 5, so they swap  ->  [2, 5]
   add(8)  ->  [2, 5, 8]      8 is bigger than its parent 2, no swap
   add(1)  ->  [2, 5, 8, 1]   1 is smaller than its parent 5, swap  ->  [2, 1, 8, 5]
                              1 is smaller than its parent 2, swap  ->  [1, 2, 8, 5]

   Array:  [ 1 ][ 2 ][ 8 ][ 5 ]            Tree:        1
   Index:    0    1    2    3                          /   \
                                                      2     8
   System.out.println(pq) -> [1, 2, 8, 5]             /
   (not sorted, but 1 is at the head)                5

-> add / offer: the new element is placed at the LAST position and moves UP (sift up) until the parent is smaller. This is O(log n)
-> poll / remove: the HEAD is taken out, the LAST element is moved to the head position and moves DOWN (sift down)
   by swapping with the smaller child until the order is correct. This is O(log n)
   EX: poll() on [1, 2, 8, 5]
   take out 1, move last element 5 to the head   ->  [5, 2, 8]
   5 is bigger than its smaller child 2, swap    ->  [2, 5, 8]
   poll() returned 1, heap is now [2, 5, 8]
-> peek: just reads index 0. O(1)
-> Default capacity is 11. When full, it grows: if capacity is less than 64 it becomes about double (old + old + 2), otherwise about 1.5x
-> When we poll all elements one by one, we get them in SORTED order (this is the idea of heap sort)

NATURAL ORDER AND OWN ORDER:-
-> Natural order: Integer smallest first, String alphabetical (A to Z, capital letters come before small letters), Double smallest first
-> Own order using Comparator (lambda) - the element for which compare gives a negative value comes first
   MAX-HEAP (biggest first):
   PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
   PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
   Order by String length:
   PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> a.length() - b.length());
   Order by a field of our own class:
   PriorityQueue<Task> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.priority, b.priority));
-> Own class: either implement Comparable and write compareTo(), or pass a Comparator in the constructor

OPERATIONS (time):-
-> add() / offer()     -> O(log n)
-> poll() / remove()   -> O(log n)
-> peek() / element()  -> O(1)
-> contains()          -> O(n)
-> remove(Object)      -> O(n)
-> Building from a Collection using the constructor -> O(n)

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() and toString() go in the HEAP ARRAY ORDER, which is NOT sorted
   EX: heap [1, 2, 8, 5] -> loop prints 1, 2, 8, 5
-> To get the sorted order, poll() one by one (this removes the elements), or copy to another PriorityQueue / sorted list first
-> No listIterator() and no descendingIterator()
-> The iterator is fail-fast. Changing the queue while looping (not through the iterator) gives ConcurrentModificationException

REAL TIME USES:-
-> Task scheduling by priority (important task first)
-> CPU or job scheduling in operating systems
-> Hospital emergency, support tickets (urgent first)
-> Dijkstra shortest path algorithm
-> Top K largest or smallest elements (use a min-heap of size K for top K largest)
-> Merge K sorted lists
-> Find the median of a stream of numbers (two heaps)
-> Event simulation (next event by time)

ADVANTAGE:-
-> Gives the highest priority element quickly (peek is O(1), poll is O(log n)) without sorting the whole data
-> Add is fast, O(log n)
-> Not fixed size, grows automatically
-> We can change the order easily using a Comparator
-> Good memory use (array based, no extra nodes)

DISADVANTAGE:-
-> Not FIFO. Equal-priority elements may come out in any order
-> Print and loop order is not sorted, which confuses beginners
-> No null allowed
-> No index access and no search by position
-> contains() and remove(Object) are O(n)
-> Not thread-safe
-> Priority is decided when the element is added. If we change a field inside an object after adding it,
   the heap does not reorder itself, so the order can go wrong

NOTE:-
-> To get the biggest first, use Collections.reverseOrder() or a Comparator. The default is smallest first
-> Do not use the print or the for-each loop to check the priority order. Use poll() or peek()
-> If the order of equal-priority elements is important, add an extra field (like insertion number) in the Comparator
-> Use PriorityQueue when we need "the best element next". For plain FIFO use ArrayDeque or LinkedList
-> PriorityQueue is a Queue but it is NOT a Deque, so it has no addFirst(), pollLast() etc.
-> For multi threads use PriorityBlockingQueue

HEAP ORDER:-
-> Heap order = the order of elements inside the PriorityQueue array, where every parent is smaller than its children (min-heap)
-> The smallest element is always at index 0 (head). The rest of the array is NOT fully sorted
-> println(pq), for-each loop, iterator() and stream() show the heap order, not the sorted order
-> To get sorted order, call poll() one by one
*/

package com.corejava.c10_collections.QueueInterface;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;

public class PriorityQueueClass
{
    public static void main(String args[])
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- PriorityQueue constructors -----------------
        // 1) PriorityQueue() -> default capacity 11, natural order (smallest first, A to Z for String)
        Queue<String> pq = new PriorityQueue<String>();

        // 2) PriorityQueue(int initialCapacity) -> given capacity, natural order
        Queue<String> c2 = new PriorityQueue<String>(20);
        System.out.println("PriorityQueue(Collection) : " + c2);

        // 3) PriorityQueue(Comparator c) -> our own order. Collections.reverseOrder() gives biggest first (Z to A)
        // comparator() is available only when the reference is PriorityQueue (or after casting a Queue reference)
        Queue<String> c3 = new PriorityQueue<String>(Collections.reverseOrder());
        c3.add("Geetha");
        c3.add("Seetha");
        c3.add("Saratha");

        // 4) PriorityQueue(int initialCapacity, Comparator c) -> given capacity and our own order(letters count)
        Queue<String> c4 = new PriorityQueue<String>(20, (a, b) -> a.length() - b.length());
        System.out.println("PriorityQueue(Collection) : " + c4);

        // 5) PriorityQueue(Collection c) -> copy elements from another collection
        Queue<String> c5 = new PriorityQueue<String>(list1);
        System.out.println("PriorityQueue(Collection) : " + c5);

        // 6) PriorityQueue(SortedSet ss) -> copy elements and the order of a SortedSet
        SortedSet<String> ss = new TreeSet<String>(list1);
        Queue<String> c6 = new PriorityQueue<String>(ss);
        System.out.println("PriorityQueue(SortedSet) : " + c6);

        // 7) PriorityQueue(PriorityQueue pq) -> copy elements and the order of another PriorityQueue
        Queue<String> c7 = new PriorityQueue<String>(c3);
        System.out.println("PriorityQueue(PriorityQueue) : " + c7);

        // ----------------- Add element to priorityqueue (add()) returns true -----------------
        System.out.println("add() returns : " + pq.add("Ram"));
        pq.add("Sita");
        pq.add("Arun");
        pq.add("Divya");
        pq.add("Ram");
        pq.add("Kavi");
        System.out.println("PriorityQueue elements in heap order (not sorted) : " + pq);   // [Arun, Divya, Kavi, Sita, Ram, Ram]

        // ----------------- Add element (offer()) returns true if added, preferred way -----------------
        System.out.println("offer() returns : " + pq.offer("Mani"));

        // ----------------- Add all elements of another collection (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        pq.addAll(extra);
        System.out.println("Add all elements of another collection : " + pq);

        // ----------------- Display priorityqueue elements using enhanced for loop(one by one) in heap order, NOT sorted -----------------
        System.out.println("PriorityQueue elements display one by one using enhanced for loop : ");
        for(String name : pq)
        {
            System.out.println(name);
        }

        // ----------------- Get the head element without removing (peek()) returns null if queue is empty -----------------
        System.out.println("Get the head element using peek() : " + pq.peek());

        // ----------------- Get the head element without removing (element()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("Get the head element using element() : " + pq.element());

        // ----------------- Checking whether element present in priorityqueue (contains()) -----------------
        System.out.println("Checking whether element present in priorityqueue : " + pq.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + pq.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) PriorityQueue does not override equals(), so it compares object reference, not elements -----------------
        Queue<String> same = new PriorityQueue<String>(pq);
        System.out.println("Check whether 2 objects are equal (same elements) : " + pq.equals(same));   // false
        System.out.println("Check object equals itself : " + pq.equals(pq));                          // true

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + pq.getClass());

        // ----------------- Find hashcode of priorityqueue (hashCode()) based on object reference -----------------
        System.out.println("Find hashcode of priorityqueue : " + pq.hashCode());

        // ----------------- Find number of elements in priorityqueue (size()) -----------------
        System.out.println("Find number of elements in priorityqueue : " + pq.size());

        // ----------------- Check whether priorityqueue is empty (isEmpty()) -----------------
        System.out.println("Check whether priorityqueue is empty : " + pq.isEmpty());

        // ----------------- Find which comparator is used (comparator()) only in PriorityQueue class, so cast the Queue reference -----------------
        System.out.println("Comparator of pq (null means natural order) : " + ((PriorityQueue<String>)pq).comparator());
        System.out.println("Is comparator given for c3 : " + (((PriorityQueue<String>)c3).comparator() != null));

        // ----------------- Convert priorityqueue to String (toString()) heap order -----------------
        System.out.println("Convert priorityqueue to String : " + pq.toString());

        // ----------------- Convert priorityqueue to Array (toArray()) heap order -----------------
        Object[] arr = pq.toArray();
        System.out.println("Convert priorityqueue to Array : " + Arrays.toString(arr));

        // ----------------- Convert priorityqueue to String Array (toArray(new String[0])) -----------------
        String[] strArr = pq.toArray(new String[0]);
        System.out.println("Convert priorityqueue to String Array : " + Arrays.toString(strArr));

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original queue is not changed
        System.out.println("Names starting with R using stream() : ");
        pq.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Copy priorityqueue (no clone() method, use constructor) -----------------
        Queue<String> copy = new PriorityQueue<String>(pq);
        System.out.println("Copy of priorityqueue using constructor : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) removes all occurrences -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if queue changed -----------------
        Queue<String> copy2 = new PriorityQueue<String>(pq);
        System.out.println("Keep only common elements with list1 : " + copy2.retainAll(list1));
        System.out.println("Copy2 after retainAll : " + copy2);

        // ----------------- Remove the head element and return it (remove()) throws NoSuchElementException if queue is empty -----------------
        System.out.println("Remove the head element using remove() : " + pq.remove());

        // ----------------- Remove the head element and return it (poll()) returns null if queue is empty -----------------
        System.out.println("Remove the head element using poll() : " + pq.poll());
        System.out.println("PriorityQueue after remove() and poll() : " + pq);

        // ----------------- Remove given element (remove(Object)) removes one occurrence, returns true -----------------
        System.out.println("Remove given element : " + pq.remove("Ram"));

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with M : " + pq.removeIf(name -> name.startsWith("M")));
        System.out.println("PriorityQueue after remove(Object) and removeIf : " + pq);

        // ----------------- Iterate elements in priorityqueue using iterator() heap order -----------------
        System.out.println("Iterate elements in priorityqueue using iterator() : ");
        Iterator<String> it = pq.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Remove element while looping using iterator remove() -----------------
        Iterator<String> it1 = pq.iterator();
        while(it1.hasNext())
        {
            if(it1.next().equals("Kavi"))
            {
                it1.remove();
            }
        }
        System.out.println("PriorityQueue after removing Kavi using iterator remove() : " + pq);

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        pq.forEach(x -> System.out.println(x));

        // ----------------- Get SORTED order by poll() one by one (use a copy, because poll() removes elements) -----------------
        Queue<String> temp = new PriorityQueue<String>(pq);
        System.out.println("Sorted order using poll() one by one : ");
        while(!temp.isEmpty())
        {
            System.out.println(temp.poll());
        }

        // ----------------- Biggest first using Collections.reverseOrder() -----------------
        c3.addAll(pq);
        System.out.println("Biggest first using reverseOrder() with poll() : ");
        while(!c3.isEmpty())
        {
            System.out.println(c3.poll());
        }

        // ----------------- Own order using Comparator (shortest name first) -----------------
        Comparator<String> byLength = (a, b) -> a.length() - b.length();
        Queue<String> byLen = new PriorityQueue<String>(byLength);
        byLen.add("Divya");
        byLen.add("Meenakshi");
        byLen.add("Ram");
        byLen.add("Sita");
        System.out.println("Shortest name first using Comparator with poll() : ");
        while(!byLen.isEmpty())
        {
            System.out.println(byLen.poll());
        }

        // ----------------- poll() and peek() return null, remove() and element() throw exception on empty queue -----------------
        Queue<String> empty = new PriorityQueue<String>();
        System.out.println("poll() on empty queue : " + empty.poll());
        System.out.println("peek() on empty queue : " + empty.peek());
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

        // ----------------- null is not allowed in priorityqueue -----------------
        try
        {
            empty.add(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("add(null) gives : " + e);
        }

        // ----------------- Clear all elements in priorityqueue (clear()) -----------------
        pq.clear();
        System.out.println("Clear all elements in priorityqueue : " + pq);
    }
}
