/*
LINKEDHASHSET:-
-> LinkedHashSet stores UNIQUE elements and keeps the INSERTION ORDER. It does NOT allow duplicates
   Real life example: a guest register. Each guest is written only once, in the order of arrival
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as a set within square brackets [2,3,4,5]. The elements come in the order they were added
-> Class hierarchy: LinkedHashSet extends HashSet. HashSet extends AbstractSet and implements Set. Set extends Collection. Collection extends Iterable
   From Java 21 LinkedHashSet also implements SequencedSet. SequencedSet extends SequencedCollection and Set
   Also implements Cloneable and Serializable
-> It is available since Java 1.4 (package java.util)
-> LinkedHashSet is NOT a List, Queue or Deque. So it has no index methods and no peek / poll / push / pop
-> We can create the object with Set, HashSet, SequencedSet (Java 21+) or LinkedHashSet reference
   ex: Set<Integer> set = new LinkedHashSet<>();                 -> Set + Collection methods
   ex: HashSet<Integer> set = new LinkedHashSet<>();             -> Set + HashSet methods + clone()
   ex: SequencedSet<Integer> set = new LinkedHashSet<>();        -> Set + addFirst, addLast, getFirst, getLast, removeFirst, removeLast, reversed (Java 21+)
   ex: LinkedHashSet<Integer> set = new LinkedHashSet<>();       -> all methods
-> The reference decides which methods we can use. With Set or HashSet reference the Java 21 sequenced methods are hidden
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: LinkedHashSet<String> set = new LinkedHashSet<String>();
-> Must import java.util.LinkedHashSet (and other classes/interfaces we use)
-> LinkedHashSet has 4 constructors (and 1 static method):
   LinkedHashSet()                                   -> initial capacity 16, load factor 0.75
   LinkedHashSet(int initialCapacity)                -> given initial capacity, load factor 0.75
   LinkedHashSet(int initialCapacity, float loadFactor) -> given initial capacity and given load factor
   LinkedHashSet(Collection c)                       -> copy elements from another collection in its order (duplicates are removed)
   LinkedHashSet.newLinkedHashSet(int numElements)   -> (Java 19+) a set that can hold the given number of elements without resizing
   Capacity must not be negative and load factor must be more than 0, else IllegalArgumentException
-> Methods of HashSet that also work here: add(), remove(), contains(), clear(), size(), isEmpty(), iterator(), clone(), spliterator(), toArray()
-> Methods from AbstractSet and Collection: addAll(), removeAll(), retainAll(), containsAll(), removeIf(), equals(), hashCode(), toString(), stream(), forEach()
-> Sequenced methods (Java 21+, only with LinkedHashSet or SequencedSet reference):
   addFirst(e)     -> adds the element at the START
   addLast(e)      -> adds the element at the END
   getFirst()      -> returns the first element. Throws NoSuchElementException if the set is empty
   getLast()       -> returns the last element. Throws NoSuchElementException if the set is empty
   removeFirst()   -> removes and returns the first element. Throws NoSuchElementException if the set is empty
   removeLast()    -> removes and returns the last element. Throws NoSuchElementException if the set is empty
   reversed()      -> returns a reverse order VIEW of the set (not a copy). Changes in the view change the set
-> Methods NOT available in LinkedHashSet:
   get(index), set(index, e), indexOf(), sort(), subList(), listIterator()      (not a List)
   peek(), poll(), push(), pop()                                               (not a Queue or Deque)
   first(), last(), ceiling(), floor()                                         (only in TreeSet)
-> We can directly print the object: System.out.println(set);
-> It does NOT allow duplicate elements. add() returns false if the element is already present and the set does not change
-> It allows ONE null element
-> It FOLLOWS insertion order (HashSet does not)
-> Adding an element that is already present does NOT change its position. add("X") of an existing X does nothing
   But addFirst("X") or addLast("X") of an existing X MOVES it to the start or the end (Java 21+)
   If we remove an element and add it again, it goes to the end
-> It is NOT thread-safe
-> How duplicates are found: first by hashCode() and then by equals() (same as HashSet)
   For our own class we must override BOTH equals() and hashCode(), otherwise duplicates are not found
-> Set.equals(other) is true only if the other object is also a Set with the same elements. ORDER DOES NOT MATTER
   So two LinkedHashSets with the same elements in different order are equal. set.equals(list) is always false
-> hashCode() of a set is the sum of the hash codes of its elements

LINKEDHASHSET INTERNAL STORAGE
 * -----------------------------
 * LinkedHashSet is built on top of LinkedHashMap.
 * HashSet        -> Uses HashMap
 * LinkedHashSet  -> Uses LinkedHashMap
 * LinkedHashSet stores elements in buckets like HashSet,
 * but it ALSO maintains insertion order using a doubly linked list.

 * INTERNAL STRUCTURE
 * ------------------
 * add("Ram");
 * add("Sita");
 * add("Arun");
 *
 * Internally:
 *
 * LinkedHashMap
 *      |
 *      v
 * TABLE (Buckets)
 * 0 -> null
 * 1 -> [Sita]
 * 2 -> null
 * 3 -> [Ram] -> [Arun]
 * Similar to HashSet, elements are stored in buckets
 * based on their hash value.

 * NODE STRUCTURE(doubly linkedlist)
 * --------------
 * HashSet Node:
 *    [ hash | key | value | next ]
 * LinkedHashSet Node:
 *    [ hash | key | value | next | before | after ]
 * before = previous inserted element
 * after  = next inserted element
 * 
 * INSERTION EXAMPLE
 * -----------------
 * set.add("Ram");
 * set.add("Sita");
 * set.add("Arun");
 * Bucket structure:
 * Bucket 1 -> [Sita]
 * Bucket 3 -> [Ram] -> [Arun]
 * Insertion-order doubly linked list:
 * null
 *   ^
 *   |
 * [Ram] <----> [Sita] <----> [Arun]
 *   |
 *   v
 * null
 * Even if Sita and Arun are stored in different buckets,
 * the doubly linked list remembers the insertion order.
 
 * ITERATION
 * ---------
 * for(String s : set)
 *     System.out.println(s);
 * Output:
 * Ram
 * Sita
 * Arun
 * Because iteration follows:
 * Ram -> Sita -> Arun
 * NOT bucket order.

 * COLLISION EXAMPLE
 * -----------------
 * Assume:
 * Ram  -> Bucket 3
 * Arun -> Bucket 3
 * Bucket Structure:
 * Bucket 3
 * [Ram] ---> [Arun]

 * Doubly Linked List:
 * [Ram] <----> [Sita] <----> [Arun]
 * So LinkedHashSet maintains:
 * 1. Bucket chain (for fast lookup)
 * 2. Doubly linked list (for insertion order)

 * DUPLICATE ELEMENT
 * -----------------
 * set.add("Ram");
 * Ram already exists.
 * Nothing added.
 * add() returns false.
 *
 * PERFORMANCE
 * -----------
 * add()      -> O(1)
 * contains() -> O(1)
 * remove()   -> O(1)
 * Slightly slower than HashSet because
 * before/after links must also be maintained.
 
 * MEMORY PICTURE
 * --------------
 *                INSERTION ORDER
 *
 *      [Ram] <----> [Sita] <----> [Arun]
 *         |                          |
 *         |                          |
 *         v                          v
 *
 * TABLE (Buckets)
 *
 * 0 -> null
 *
 * 1 -> [Sita]
 *
 * 2 -> null
 *
 * 3 -> [Ram] -> [Arun]

OPERATIONS (time):-
-> add(), remove(), contains()                                          -> O(1) on average (O(log n) in the worst case)
-> addFirst(), addLast(), getFirst(), getLast(), removeFirst(), removeLast() -> O(1)
-> reversed()                                                           -> O(1) (it is only a view)
-> size(), isEmpty()                                                    -> O(1)
-> iteration, toArray(), forEach()                                      -> O(size)
-> clear()                                                              -> O(capacity)
-> addAll(), removeAll(), retainAll(), containsAll()                    -> depends on the sizes of the collections
   (removeAll() is slow when the argument is a List. Use a Set as the argument)

SET OPERATIONS (the order is kept):-
-> Union (all elements of both)          -> a.addAll(b)
-> Intersection (common elements)        -> a.retainAll(b)
-> Difference (in a but not in b)        -> a.removeAll(b)
-> Subset check (all of b are in a)      -> a.containsAll(b)
   (These methods change set a. Make a copy first: new LinkedHashSet<>(a))

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() all work, in INSERTION ORDER
-> No listIterator() and no descendingIterator(). For the reverse order use reversed() (Java 21+)
-> The iterator is FAIL-FAST. Changing the set while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove() or removeIf()

REAL TIME USES:-
-> Remove duplicates from a list and keep the order of first occurrence: new LinkedHashSet<>(list)
-> Unique browsing history, unique recent searches (in order)
-> Unique tags, unique words or unique ids that must be shown in the order they were added
-> Ordered unique results of a query
-> Fast "is this element present" check when the order also matters

ADVANTAGE:-
-> No duplicates and the insertion order is kept
-> add(), remove() and contains() are fast, O(1) on average
-> Iteration is predictable and faster than HashSet when the capacity is big (O(size))
-> Not fixed size, grows automatically
-> Allows one null element
-> From Java 21 we can work at both ends: addFirst(), addLast(), getFirst(), getLast(), removeFirst(), removeLast(), reversed()
-> Good for set operations (union, intersection, difference) with a predictable order

DISADVANTAGE:-
-> More memory than HashSet (2 extra references for every entry)
-> Slightly slower than HashSet for add and remove (the linked list must also be updated)
-> No access by index
-> Not sorted. It keeps the insertion order, not the sorted order
-> Needs correct equals() and hashCode() in our own classes
-> Changing a mutable element after adding it can break contains() and remove()
-> Not thread-safe
-> Iterator is fail-fast

NOTE:-
-> Use LinkedHashSet when we need unique elements AND insertion order. Use HashSet when the order is not needed (less memory and slightly faster). Use TreeSet for sorted order
-> For a thread-safe set use Collections.synchronizedSet(new LinkedHashSet<>()). ConcurrentHashMap.newKeySet() does not keep the order
-> For an LRU cache use LinkedHashMap with access order, not LinkedHashSet
-> To keep the order of first occurrence when removing duplicates from a list, use LinkedHashSet (HashSet would change the order)
-> To use addFirst(), getFirst(), reversed() etc. we need Java 21+ and the LinkedHashSet or SequencedSet reference
-> Use a Set as the argument of removeAll(), retainAll() and containsAll() for better speed
-> Methods that are available in Object class, Iterable interface, Collection interface, Set interface and HashSet class all work in LinkedHashSet class
*/
package com.corejava.c10_collections.SetInterface;
import java.util.LinkedHashSet;
import java.util.SequencedSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;

public class LinkedHashSetClass
{
    // Class WITHOUT equals() and hashCode() -> LinkedHashSet cannot find duplicates (uses object address)
    static class Student1
    {
        String name;

        Student1(String name)
        {
            this.name = name;
        }
    }

    // Class WITH equals() and hashCode() -> LinkedHashSet finds duplicates by name
    static class Student2
    {
        String name;

        Student2(String name)
        {
            this.name = name;
        }

        @Override
        public boolean equals(Object o)
        {
            if(this == o)
            {
                return true;
            }
            if(!(o instanceof Student2))
            {
                return false;
            }
            return name.equals(((Student2)o).name);
        }

        @Override
        public int hashCode()
        {
            return Objects.hash(name);
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- LinkedHashSet constructors (4) + 1 static method -----------------
        // LinkedHashSet is built on a LinkedHashMap inside (hash table + doubly linked list). Default initial capacity is 16 and load factor 0.75
        // The order of elements is the INSERTION ORDER, so the output order below is always the same
        // Use LinkedHashSet reference to get everything (Set, HashSet, clone() and the Java 21 sequenced methods addFirst, getFirst, reversed etc.)
        // With Set or HashSet reference the sequenced methods are hidden. With SequencedSet reference (Java 21+) they are available

        // 1) LinkedHashSet() -> initial capacity 16, load factor 0.75
        LinkedHashSet<String> s = new LinkedHashSet<String>();
        System.out.println("LinkedHashSet() -> size : " + s.size());

        // 2) LinkedHashSet(int initialCapacity) -> given initial capacity
        LinkedHashSet<String> s1 = new LinkedHashSet<String>(20);
        System.out.println("LinkedHashSet(20) -> size : " + s1.size());

        // 3) LinkedHashSet(int initialCapacity, float loadFactor) -> table grows when elements > capacity * loadFactor
        LinkedHashSet<String> s2 = new LinkedHashSet<String>(16, 0.5f);
        for(int i = 1; i <= 6; i++)
        {
            s2.add("N" + i);
        }
        System.out.println("LinkedHashSet(16, 0.5f) after adding 6 elements : " + s2);   // [N1, N2, N3, N4, N5, N6]

        // 4) LinkedHashSet(Collection c) -> copy elements of another collection in its order (duplicates are removed)
        LinkedHashSet<String> s3 = new LinkedHashSet<String>(list1);
        System.out.println("LinkedHashSet(Collection) : " + s3);   // [Ram, Sita, Arun]

        // 5) LinkedHashSet.newLinkedHashSet(int numElements) -> Java 19+, a set that can hold the given number of elements without resizing
        LinkedHashSet<String> s4 = LinkedHashSet.newLinkedHashSet(10);
        System.out.println("LinkedHashSet.newLinkedHashSet(10) -> size : " + s4.size());

        try
        {
            new LinkedHashSet<String>(-1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("LinkedHashSet(-1) gives : " + e);
        }

        // ----------------- Main set for operations -----------------
        LinkedHashSet<String> set = new LinkedHashSet<String>();

        // ----------------- Add element at the end (add()) returns true if added, false if the element is already present -----------------
        System.out.println("add(\"Ram\") returns : " + set.add("Ram"));
        set.add("Sita");
        set.add("Arun");
        set.add("Divya");
        System.out.println("add(\"Ram\") again returns (duplicate) : " + set.add("Ram"));
        set.add("Kavi");
        System.out.println("Set elements (insertion order, no duplicates) : " + set);   // [Ram, Sita, Arun, Divya, Kavi]

        // ----------------- Add all elements of another collection (addAll()) returns true if the set changed -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        System.out.println("addAll() returns : " + set.addAll(extra));
        System.out.println("addAll() of same elements again returns : " + set.addAll(extra));   // false
        System.out.println("Add all elements of another collection : " + set);   // [Ram, Sita, Arun, Divya, Kavi, Priya, Hari]

        // ----------------- Add new element at the start (addFirst()) - Java 21+ -----------------
        set.addFirst("Anu");
        System.out.println("Add new element at start : " + set);   // [Anu, Ram, Sita, Arun, Divya, Kavi, Priya, Hari]

        // ----------------- Add new element at the end (addLast()) - Java 21+ -----------------
        set.addLast("Vijay");
        System.out.println("Add new element at end : " + set);     // [Anu, Ram, Sita, Arun, Divya, Kavi, Priya, Hari, Vijay]

        // ----------------- addLast() / addFirst() of an element that is already present MOVES it to the end / start (add() does not move it) -----------------
        System.out.println("add(\"Sita\") of existing element returns : " + set.add("Sita") + ", order not changed : " + set);
        set.addLast("Ram");
        System.out.println("addLast(\"Ram\") moves Ram to the end : " + set);       // [Anu, Sita, Arun, Divya, Kavi, Priya, Hari, Vijay, Ram]
        set.addFirst("Ram");
        System.out.println("addFirst(\"Ram\") moves Ram to the start : " + set);    // [Ram, Anu, Sita, Arun, Divya, Kavi, Priya, Hari, Vijay]

        // ----------------- Display LinkedHashSet elements using enhanced for loop(one by one) in insertion order -----------------
        System.out.println("Set elements display one by one using enhanced for loop : ");
        for(String name : set)
        {
            System.out.println(name);
        }

        // ----------------- Get the first element (getFirst()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("Get the first element in set : " + set.getFirst());   // Ram

        // ----------------- Get the last element (getLast()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("Get the last element in set : " + set.getLast());     // Vijay

        // ----------------- Checking whether element present in set (contains()) fast, O(1) on average -----------------
        System.out.println("Checking whether element present in set : " + set.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) subset check -----------------
        System.out.println("Checking whether all elements of other collection present : " + set.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) true only if the other object is also a Set with the same elements, ORDER DOES NOT MATTER -----------------
        LinkedHashSet<String> same = new LinkedHashSet<String>(set);
        System.out.println("Check equals with another set (same elements) : " + set.equals(same));   // true
        LinkedHashSet<String> other = new LinkedHashSet<String>(set.reversed());
        System.out.println("Other set in reverse order : " + other);
        System.out.println("Check equals with the reverse order set : " + set.equals(other));         // true, order is ignored
        System.out.println("Check equals with a list (not a Set) : " + set.equals(list1));            // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + set.getClass());

        // ----------------- Find hashcode of set (hashCode()) sum of hash codes of all elements, so equal sets have equal hash codes -----------------
        System.out.println("Find hashcode of set : " + set.hashCode());
        System.out.println("Hashcode of reverse order set : " + other.hashCode());

        // ----------------- Find number of elements in set (size()) -----------------
        System.out.println("Find number of elements in set : " + set.size());   // 9

        // ----------------- Check whether set is empty (isEmpty()) -----------------
        System.out.println("Check whether set is empty : " + set.isEmpty());

        // ----------------- Remove given element (remove(Object)) returns true if it was present, false if not -----------------
        System.out.println("Remove given element : " + set.remove("Hari"));
        System.out.println("Remove same element again : " + set.remove("Hari"));

        // ----------------- Remove the first element and return it (removeFirst()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("Remove the first element : " + set.removeFirst());   // Ram

        // ----------------- Remove the last element and return it (removeLast()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("Remove the last element : " + set.removeLast());     // Vijay
        System.out.println("Set after remove methods : " + set);                  // [Anu, Sita, Arun, Divya, Kavi, Priya]

        // ----------------- Remove elements by condition (removeIf()) -----------------
        set.add("Ravi");
        set.add("Rani");
        System.out.println("Set before removeIf : " + set);
        System.out.println("Remove names starting with R : " + set.removeIf(name -> name.startsWith("R")));   // removes Ravi, Rani
        System.out.println("Set after removeIf : " + set);   // [Anu, Sita, Arun, Divya, Kavi, Priya]

        // ----------------- Reverse order view of set (reversed()) - Java 21+ it is a VIEW, not a copy -----------------
        System.out.println("Reverse the elements in set : " + set.reversed());              // [Priya, Kavi, Divya, Arun, Sita, Anu]
        System.out.println("First element of the reverse view : " + set.reversed().getFirst());   // Priya

        // ----------------- Convert set to String (toString()) -----------------
        System.out.println("Convert set to String : " + set.toString());

        // ----------------- Convert set to Array (toArray()) -----------------
        Object[] arr = set.toArray();
        System.out.println("Convert set to Array : " + Arrays.toString(arr));

        // ----------------- Convert set to String Array (toArray(new String[0])) -----------------
        String[] strArr = set.toArray(new String[0]);
        System.out.println("Convert set to String Array : " + Arrays.toString(strArr));

        // ----------------- Convert set to String Array (toArray(String[]::new)) Java 11+ -----------------
        String[] strArr2 = set.toArray(String[]::new);
        System.out.println("Convert set to String Array using String[]::new : " + Arrays.toString(strArr2));

        // ----------------- Display elements using stream (follows insertion order) -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original set is not changed
        System.out.println("Names starting with K using stream() : ");
        set.stream().filter(n -> n.startsWith("K")).forEach(System.out::println);

        // ----------------- Count elements using stream -----------------
        System.out.println("Count of names using stream().count() : " + set.stream().count());

        // ----------------- Find size using spliterator (advanced, rarely used) -----------------
        System.out.println("spliterator().estimateSize() : " + set.spliterator().estimateSize());

        // ----------------- Iterate elements using iterator() in insertion order -----------------
        System.out.println("Iterate elements using iterator() : ");
        Iterator<String> it = set.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Remove element while looping using iterator remove() (safe way) -----------------
        Iterator<String> it1 = set.iterator();
        while(it1.hasNext())
        {
            if(it1.next().equals("Kavi"))
            {
                it1.remove();
            }
        }
        System.out.println("Set after removing Kavi using iterator remove() : " + set);   // [Anu, Sita, Arun, Divya, Priya]

        // ----------------- Copy set using constructor (keeps the order) -----------------
        LinkedHashSet<String> copy = new LinkedHashSet<String>(set);
        System.out.println("Copy of set by constructor : " + copy);

        // ----------------- Copy set using clone() (needs a cast, shallow copy, keeps the order) -----------------
        LinkedHashSet<String> cl = (LinkedHashSet<String>)set.clone();
        System.out.println("Copy of LinkedHashSet using clone() : " + cl);

        // ----------------- Remove all elements which are present in other collection (removeAll()) returns true if the set changed -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);   // [Anu, Divya, Priya]

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if the set changed, order is kept -----------------
        System.out.println("Keep only common elements with list1 : " + set.retainAll(list1));
        System.out.println("Set after retainAll : " + set);   // [Sita, Arun]

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        set.forEach(x -> System.out.println(x));

        // ================= SequencedSet REFERENCE (Java 21+) =================
        SequencedSet<String> seq = new LinkedHashSet<String>(list1);
        seq.addFirst("Zed");
        System.out.println("SequencedSet reference after addFirst(\"Zed\") : " + seq + ", first : " + seq.getFirst() + ", last : " + seq.getLast());   // [Zed, Ram, Sita, Arun]

        // ================= INSERTION ORDER IS KEPT, ADD OF EXISTING ELEMENT DOES NOT CHANGE THE POSITION =================
        LinkedHashSet<String> t = new LinkedHashSet<String>(Arrays.asList("X", "Y", "Z"));
        System.out.println("Set t : " + t);                                      // [X, Y, Z]
        System.out.println("add(\"X\") returns : " + t.add("X") + ", set t : " + t);   // false, [X, Y, Z]
        t.remove("X");
        t.add("X");
        System.out.println("After remove(\"X\") and add(\"X\") X goes to the end : " + t);   // [Y, Z, X]

        // ================= SET OPERATIONS (union, intersection, difference, subset) - order of insertion is kept =================
        LinkedHashSet<Integer> a = new LinkedHashSet<Integer>(Arrays.asList(4, 3, 2, 1));
        LinkedHashSet<Integer> b = new LinkedHashSet<Integer>(Arrays.asList(6, 5, 4, 3));
        System.out.println("Set a : " + a + ", Set b : " + b);

        // Union (all elements of both) -> addAll()
        LinkedHashSet<Integer> union = new LinkedHashSet<Integer>(a);
        union.addAll(b);
        System.out.println("Union (addAll) : " + union);                         // [4, 3, 2, 1, 6, 5]

        // Intersection (common elements) -> retainAll()
        LinkedHashSet<Integer> intersection = new LinkedHashSet<Integer>(a);
        intersection.retainAll(b);
        System.out.println("Intersection (retainAll) : " + intersection);        // [4, 3]

        // Difference (in a but not in b) -> removeAll()
        LinkedHashSet<Integer> difference = new LinkedHashSet<Integer>(a);
        difference.removeAll(b);
        System.out.println("Difference a - b (removeAll) : " + difference);      // [2, 1]

        // Subset check -> containsAll()
        System.out.println("Is {2, 1} a subset of a (containsAll) : " + a.containsAll(Arrays.asList(2, 1)));   // true

        // ================= REMOVE DUPLICATES FROM A LIST AND KEEP THE ORDER OF FIRST OCCURRENCE =================
        List<String> withDuplicates = Arrays.asList("A", "B", "A", "C", "B");
        LinkedHashSet<String> unique = new LinkedHashSet<String>(withDuplicates);
        System.out.println("List with duplicates : " + withDuplicates);
        System.out.println("Unique elements using LinkedHashSet (order kept) : " + unique);   // [A, B, C]

        // ================= NULL IS ALLOWED (only one null) =================
        LinkedHashSet<String> nullSet = new LinkedHashSet<String>();
        System.out.println("add(null) returns : " + nullSet.add(null));
        System.out.println("add(null) again returns : " + nullSet.add(null));
        System.out.println("contains(null) : " + nullSet.contains(null));
        System.out.println("Set with null : " + nullSet + ", size : " + nullSet.size());

        // ================= CUSTOM CLASS: equals() and hashCode() are needed to find duplicates =================
        LinkedHashSet<Student1> sp1 = new LinkedHashSet<Student1>();
        sp1.add(new Student1("Ram"));
        sp1.add(new Student1("Ram"));
        System.out.println("Set of class WITHOUT equals() and hashCode(), size : " + sp1.size());   // 2 (duplicate not found)

        LinkedHashSet<Student2> sp2 = new LinkedHashSet<Student2>();
        sp2.add(new Student2("Ram"));
        sp2.add(new Student2("Ram"));
        System.out.println("Set of class WITH equals() and hashCode(), size : " + sp2.size());      // 1 (duplicate found)

        // ================= EMPTY SET: getFirst(), getLast(), removeFirst(), removeLast() throw NoSuchElementException =================
        LinkedHashSet<String> empty = new LinkedHashSet<String>();
        try
        {
            empty.getFirst();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("getFirst() on empty set gives : " + e);
        }
        try
        {
            empty.removeLast();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("removeLast() on empty set gives : " + e);
        }

        // ================= FAIL-FAST ITERATOR: changing the set while looping gives ConcurrentModificationException =================
        LinkedHashSet<String> ff = new LinkedHashSet<String>(Arrays.asList("A", "B", "C"));
        try
        {
            for(String item : ff)
            {
                ff.add(item);
                ff.add("D");
            }
        }
        catch(ConcurrentModificationException e)
        {
            System.out.println("Changing set while looping gives : " + e);
        }

        // ================= NO INDEX METHODS =================
        // set.get(0), set.indexOf("Ram"), set.set(0, "X"), set.sort(null), set.subList(0, 1) -> compile error, LinkedHashSet is not a List
        // peek(), poll(), push(), pop() -> compile error, LinkedHashSet is not a Queue or Deque

        // ----------------- Clear all elements in set (clear()) -----------------
        set.clear();
        System.out.println("Clear all elements in set : " + set);
    }
}