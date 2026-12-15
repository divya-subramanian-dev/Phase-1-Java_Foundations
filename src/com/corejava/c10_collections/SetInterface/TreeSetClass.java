/*
TREESET:-
-> TreeSet stores UNIQUE elements in SORTED order. It does NOT allow duplicates
   Real life example: a rank list or a dictionary. Each name is written only once, and always in sorted order
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as a set within square brackets [2,3,4,5]. The elements are always in sorted order
-> Class hierarchy: TreeSet extends AbstractSet. It implements NavigableSet, Cloneable and Serializable
   NavigableSet extends SortedSet. SortedSet extends Set. Set extends Collection. Collection extends Iterable
   From Java 21 SortedSet also extends SequencedSet
-> It is available since Java 1.2 (package java.util). The navigation methods (floor, ceiling etc.) are available since Java 1.6
-> TreeSet is NOT a List, Queue or Deque. So it has no index methods and no peek / poll / push / pop
-> TreeSet is NOT a HashSet. We cannot create it with a HashSet reference
-> We can create the object with Set, SortedSet, NavigableSet, SequencedSet (Java 21+) or TreeSet reference
   ex: Set<Integer> set = new TreeSet<>();                    -> only Set + Collection methods
   ex: SortedSet<Integer> set = new TreeSet<>();              -> Set + SortedSet methods (first, last, headSet, tailSet, subSet, comparator)
   ex: NavigableSet<Integer> set = new TreeSet<>();           -> Set + SortedSet + NavigableSet methods (floor, ceiling, higher, lower, pollFirst, pollLast, descendingSet, descendingIterator)
   ex: TreeSet<Integer> set = new TreeSet<>();                -> all methods, including clone()
-> The reference decides which methods we can use. The object is always a TreeSet
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: TreeSet<String> set = new TreeSet<String>();
-> Must import java.util.TreeSet (and other classes/interfaces we use)
-> TreeSet has 4 constructors:
   TreeSet()                      -> natural order (smallest first)
   TreeSet(Comparator c)          -> our own order
   TreeSet(Collection c)          -> copy elements from another collection in natural order (duplicates are removed)
   TreeSet(SortedSet s)           -> copy elements AND the order (comparator) of the SortedSet
   There is no capacity and no load factor in TreeSet
   Note: new TreeSet<>(collection) uses natural order even if the collection is a SortedSet, when the reference type is Collection
-> Methods of TreeSet class:
   add(), addAll(), remove(), contains(), clear(), size(), isEmpty(), iterator(), clone(), spliterator(), comparator()
   first(), last(), pollFirst(), pollLast()
   lower(), floor(), ceiling(), higher()
   headSet(), tailSet(), subSet()
   descendingSet(), descendingIterator()
-> Methods from AbstractSet and Collection: addAll(), removeAll(), retainAll(), containsAll(), removeIf(), equals(), hashCode(), toString(), toArray(), stream(), forEach()
-> Sequenced methods (Java 21+):
   getFirst()      -> same as first()
   getLast()       -> same as last()
   removeFirst()   -> removes and returns the first element. Throws NoSuchElementException if the set is empty
   removeLast()    -> removes and returns the last element. Throws NoSuchElementException if the set is empty
   reversed()      -> reverse order view (same as descendingSet())
   addFirst(e) and addLast(e) -> NOT supported. They throw UnsupportedOperationException, because the position is decided by the sort order
-> Methods NOT available in TreeSet:
   get(index), set(index, e), indexOf(), sort(), subList(), listIterator()      (not a List)
   peek(), poll(), push(), pop()                                               (not a Queue or Deque)
-> We can directly print the object: System.out.println(set);
-> It does NOT allow duplicate elements. add() returns false if the element is already present and the set does not change
-> It does NOT allow null with natural order. add(null), contains(null) and remove(null) throw NullPointerException
   null is possible only with a Comparator that handles null, for example Comparator.nullsFirst(Comparator.naturalOrder())
-> It follows SORTED order (not insertion order)
-> It is NOT thread-safe
-> Natural order: Integer smallest first, String dictionary order (capital letters come before small letters), Double smallest first
-> The elements must be COMPARABLE (the class implements Comparable) and of the SAME type. Otherwise ClassCastException
   Or we give a Comparator in the constructor
-> How duplicates are found: by compareTo() or compare() returning 0. NOT by equals() and hashCode()
   So two different objects that compare as 0 are treated as duplicates and the second one is NOT added
   EX: new TreeSet<>(Comparator.comparing(String::length)) keeps only one name for each length
   Rule: compareTo() should be consistent with equals(), otherwise the set does not follow the Set rules
-> Comparator rule: compare(a, b) negative -> a comes first, positive -> b comes first, 0 -> duplicates
   Biggest first:            new TreeSet<>(Collections.reverseOrder())
   Ignore case:              new TreeSet<>(String.CASE_INSENSITIVE_ORDER)
   Length then name:         new TreeSet<>(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()))
   By field of own class:    new TreeSet<>(Comparator.comparing(Student::getMarks).thenComparing(Student::getName))
-> Set.equals(other) is true only if the other object is also a Set with the same elements. Order does not matter. set.equals(list) is always false

NAVIGATION METHODS (NavigableSet, they return null if there is no such element):-
   lower(e)     -> greatest element STRICTLY LESS than e
   floor(e)     -> greatest element LESS THAN OR EQUAL to e
   ceiling(e)   -> smallest element GREATER THAN OR EQUAL to e
   higher(e)    -> smallest element STRICTLY GREATER than e
   EX: set = [10, 20, 30, 40]
   lower(20) -> 10, floor(20) -> 20, floor(25) -> 20, ceiling(20) -> 20, ceiling(25) -> 30, higher(20) -> 30, lower(10) -> null, higher(40) -> null
   first() / last()          -> smallest / biggest element. Throw NoSuchElementException if the set is empty
   pollFirst() / pollLast()  -> remove and return the smallest / biggest element. Return null if the set is empty

SUB SETS (they are live VIEWS of the set, not copies):-
   headSet(to)                                -> elements STRICTLY LESS than to
   headSet(to, inclusive)                     -> choose whether to is included
   tailSet(from)                              -> elements GREATER THAN OR EQUAL to from
   tailSet(from, inclusive)                   -> choose whether from is included
   subSet(from, to)                           -> from is included, to is NOT included
   subSet(from, fromInclusive, to, toInclusive) -> choose both
   EX: set = [10, 20, 30, 40]
   headSet(30) -> [10, 20], tailSet(30) -> [30, 40], subSet(20, 40) -> [20, 30]
-> A change in the set shows in the view, and a change through the view changes the set
-> Adding an element outside the range of a view gives IllegalArgumentException
-> These methods return a NEW view. They do not change the original set

TREESET INTERNAL STORAGE
========================
 TreeSet does NOT use HashMap or buckets.
 TreeSet internally uses a TreeMap.
 TreeSet
    |
    v
 TreeMap
    |
    v
 Red-Black Tree (Self-Balancing Binary Search Tree)
 Elements are stored in sorted order.
 
 HOW ELEMENTS ARE STORED
 -----------------------
 TreeSet<Integer> set = new TreeSet<>();
 set.add(50);
 set.add(20);
 set.add(70);
 set.add(10);
 set.add(30);
 Internally TreeMap stores:

                 50
                /  \
              20    70
             /  \
           10   30

 This is a Red-Black Tree.

 NODE STRUCTURE
 --------------
 TreeMap Node:
     [ key | left | right | parent | color ]
 key    = our TreeSet element
 left   = left child
 right  = right child
 parent = parent node
 color  = RED or BLACK
 
 ADDING AN ELEMENT
 -----------------
 set.add(50);
                 50


 set.add(20);
                 50
                /
              20

 set.add(70);
                 50
                /  \
              20    70
 
 TreeSet places elements according
 to their natural ordering (or Comparator).
 
 DUPLICATE CHECK
 ---------------
     set.add(50);
 TreeSet compares:
     50.compareTo(50) == 0
 Element already exists.
 Nothing is added.
 add() returns false.

 SEARCH
 ------
 set.contains(30);

                50
               /
             20
               \
                30

 Comparison flow:

 30 < 50 -> go left
 30 > 20 -> go right
 Found 30
 
 BALANCING
 ---------
 TreeSet uses a Red-Black Tree.
 After insertion/deletion,
 TreeMap may perform:
 - Recoloring
 - Left Rotation
 - Right Rotation
 to keep the tree balanced

 SORTED ORDER
 ------------
 TreeSet<Integer> set = new TreeSet<>();
 set.add(50);
 set.add(10);
 set.add(70);
 set.add(20);
 Tree structure:
                 50
                /  \
              10    70
                \
                 20

 Iteration output:
 10
 20
 50
 70
 TreeSet always returns elements
  in sorted order.
 
 PERFORMANCE
 -----------
 HashSet:
 add()      -> O(1) average
 contains() -> O(1) average
 remove()   -> O(1) average
 TreeSet:
 add()      -> O(log n)
 contains() -> O(log n)
 remove()   -> O(log n)
 Slightly slower than HashSet,
 but elements remain sorted
 FINAL MEMORY PICTURE
 --------------------
 TreeSet
    |
    v
 TreeMap
    |
    v
                 50
                /  \
              20    70
             /  \
           10   30


RED-BLACK TREE (RBT)
===============================
TreeSet internally uses a TreeMap,
and TreeMap stores elements in a
Red-Black Tree (Self-Balancing BST).

BST RULE
--------
LLeft Child  < Parent
 Right Child > Parent

 Example:

         50
        /  \
      20    70
     / \
   10  30

Here:
10 < 20 < 30 < 50 < 70

RED-BLACK TREE
--------------
Each node has an additional color:
RED or BLACK
Example:

          50(B)
         /     \
      20(B)    70(B)
      /   \
   10(R) 30(R)

 B = Black
 R = Red

 WHY COLORS?
 -----------
 -> Colors help TreeMap keep the tree balanced.
 -> If the tree becomes unbalanced, TreeMap performs rotations and recoloring.
-> This prevents the tree from becoming a linked list.
-> initially assign Red color to element 
-> same colors not get adjacent 

 PERFORMANCE
 -----------
 add()      -> O(log n)
 contains() -> O(log n)
 remove()   -> O(log n)

 MEMORY TRICK
 ------------
 ->Values decide POSITION.
 -> Left  < Parent < Right
 -> Colors decide BALANCE.
 Note:
 Red/Black colors are assigned by the
 Red-Black Tree algorithm, not by the
 element values.

OPERATIONS (time):-
-> add(), remove(), contains()                                   -> O(log n)
-> first(), last(), pollFirst(), pollLast(), floor(), ceiling(), higher(), lower() -> O(log n)
-> headSet(), tailSet(), subSet(), descendingSet(), reversed()   -> O(1) to create the view
-> size(), isEmpty()                                             -> O(1) for the full set (size() of a sub set view can be O(n))
-> iteration, toArray(), forEach()                               -> O(n)
-> addAll(), removeAll(), retainAll(), containsAll()             -> depends on the sizes of the collections

SET OPERATIONS (the result is sorted):-
-> Union (all elements of both)          -> a.addAll(b)
-> Intersection (common elements)        -> a.retainAll(b)
-> Difference (in a but not in b)        -> a.removeAll(b)
-> Subset check (all of b are in a)      -> a.containsAll(b)
   (These methods change set a. Make a copy first: new TreeSet<>(a))

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() all work, in SORTED ORDER
-> descendingIterator() or descendingSet() or reversed() (Java 21+) for the reverse order
-> No listIterator()
-> The iterator is FAIL-FAST. Changing the set while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove() or removeIf()

REAL TIME USES:-
-> Sorted unique list: leader board, rank list, sorted unique names or ids
-> Range queries: all elements between 2 values (subSet), above a value (tailSet), below a value (headSet)
-> Find the nearest value: the next higher time slot, the nearest price (floor, ceiling)
-> Top N or bottom N: descendingIterator() or pollFirst() / pollLast()
-> Auto complete: all words starting with a prefix using subSet(prefix, prefix + Character.MAX_VALUE)
-> Scheduling events in time order and picking the next event with pollFirst()
-> Remove duplicates from data and sort it in one step: new TreeSet<>(list)

ADVANTAGE:-
-> No duplicates and the elements are always sorted
-> Gives navigation methods (floor, ceiling, higher, lower) and range views (headSet, tailSet, subSet) that HashSet and LinkedHashSet do not have
-> add(), remove() and contains() are O(log n), which is guaranteed even in the worst case
-> We can change the order easily using a Comparator
-> Not fixed size, grows automatically
-> Smallest and biggest elements are available quickly (first, last, pollFirst, pollLast)

DISADVANTAGE:-
-> Slower than HashSet and LinkedHashSet (O(log n) instead of O(1))
-> No null with natural order
-> Elements must be Comparable (or a Comparator is needed) and of the same type
-> Duplicates are decided by compareTo(), so a wrong compareTo() or Comparator silently loses elements
-> More memory than HashSet (a node object with 3 references for each element)
-> No access by index
-> addFirst() and addLast() are not supported
-> Changing a mutable element after adding it can break contains() and remove()
-> Not thread-safe
-> Iterator is fail-fast

NOTE:-
-> Use TreeSet when we need unique elements in sorted order, or range and nearest value queries. Use HashSet when order is not needed (faster). Use LinkedHashSet for insertion order
-> For a thread-safe sorted set use ConcurrentSkipListSet or Collections.synchronizedSortedSet(new TreeSet<>())
-> To see all methods we must use the TreeSet or NavigableSet reference. The SortedSet reference hides floor, ceiling, higher, lower, pollFirst, pollLast, descendingSet, descendingIterator and clone()
-> To avoid losing elements in a Comparator, compare by every field that makes elements different (use thenComparing())
-> Make the class of the elements implement Comparable, or give a Comparator in the constructor
-> If the sorted order is only needed once, it is faster to put the data in an ArrayList and call Collections.sort()
-> Use a Set as the argument of removeAll(), retainAll() and containsAll() for better speed
-> Methods that are available in Object class, Iterable interface, Collection interface, Set interface, SortedSet interface and NavigableSet interface all work in TreeSet class
*/
package com.corejava.c10_collections.SetInterface;
import java.util.TreeSet;
import java.util.SortedSet;
import java.util.NavigableSet;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;

public class TreeSetClass
{
    // compareTo() uses only marks -> two students with the same marks are treated as DUPLICATES (compareTo returns 0)
    static class Student1 implements Comparable<Student1>
    {
        String name;
        int marks;

        Student1(String name, int marks)
        {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student1 other)
        {
            return Integer.compare(this.marks, other.marks);
        }
    }

    // compareTo() uses marks first and then name -> students with the same marks are NOT duplicates
    static class Student2 implements Comparable<Student2>
    {
        String name;
        int marks;

        Student2(String name, int marks)
        {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student2 other)
        {
            int c = Integer.compare(this.marks, other.marks);
            if(c != 0)
            {
                return c;
            }
            return this.name.compareTo(other.name);
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- TreeSet constructors (4) -----------------
        // TreeSet is built on a TreeMap inside (red-black tree). There is no capacity and no load factor
        // The elements are always SORTED. Natural order: String A to Z (capital letters before small letters), Integer smallest first
        // Use TreeSet reference to get everything (Set, SortedSet, NavigableSet, clone() and the Java 21 sequenced methods)
        // With SortedSet reference the NavigableSet methods (floor, ceiling, pollFirst, descendingSet etc.) and clone() are hidden

        // 1) TreeSet() -> natural order
        TreeSet<String> s = new TreeSet<String>();
        System.out.println("TreeSet() -> " + s);

        // 2) TreeSet(Comparator c) -> our own order. Collections.reverseOrder() gives biggest first (Z to A)
        TreeSet<String> c2 = new TreeSet<String>(Collections.reverseOrder());
        c2.add("Ram");
        c2.add("Sita");
        c2.add("Arun");
        System.out.println("TreeSet(Comparator) : " + c2);   // [Sita, Ram, Arun]

        // 3) TreeSet(Collection c) -> copy elements of another collection, sorted in natural order (duplicates are removed)
        TreeSet<String> c3 = new TreeSet<String>(list1);
        System.out.println("TreeSet(Collection) : " + c3);   // [Arun, Ram, Sita]

        // 4) TreeSet(SortedSet s) -> copy elements AND the order (comparator) of the SortedSet
        TreeSet<String> c4 = new TreeSet<String>(c2);
        System.out.println("TreeSet(SortedSet) keeps the order of c2 : " + c4);   // [Sita, Ram, Arun]

        // Same set through a Collection reference -> the Collection constructor is used, so natural order is used
        Collection<String> col = c2;
        TreeSet<String> c5 = new TreeSet<String>(col);
        System.out.println("TreeSet(Collection) with a Collection reference uses natural order : " + c5);   // [Arun, Ram, Sita]

        // ----------------- Main set for operations -----------------
        TreeSet<String> set = new TreeSet<String>();

        // ----------------- Add element (add()) returns true if added, false if the element is already present. The set is sorted after every add -----------------
        System.out.println("add(\"Ram\") returns : " + set.add("Ram"));
        set.add("Sita");
        set.add("Arun");
        set.add("Divya");
        System.out.println("add(\"Ram\") again returns (duplicate) : " + set.add("Ram"));
        set.add("Kavi");
        System.out.println("Set elements (sorted, no duplicates) : " + set);   // [Arun, Divya, Kavi, Ram, Sita]

        // ----------------- Add all elements of another collection (addAll()) returns true if the set changed -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        System.out.println("addAll() returns : " + set.addAll(extra));
        System.out.println("addAll() of same elements again returns : " + set.addAll(extra));   // false
        System.out.println("Add all elements of another collection : " + set);   // [Arun, Divya, Hari, Kavi, Priya, Ram, Sita]

        // ----------------- addFirst() and addLast() are NOT supported in TreeSet (Java 21+), the position is decided by the sort order -----------------
        try
        {
            set.addFirst("Anu");
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("addFirst() gives : " + e);
        }
        try
        {
            set.addLast("Zed");
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("addLast() gives : " + e);
        }

        // ----------------- Display TreeSet elements using enhanced for loop(one by one) in sorted order -----------------
        System.out.println("Set elements display one by one using enhanced for loop : ");
        for(String name : set)
        {
            System.out.println(name);
        }

        // ----------------- Get the first (smallest) element (first()) throws NoSuchElementException if set is empty -----------------
        System.out.println("first() : " + set.first());   // Arun

        // ----------------- Get the last (biggest) element (last()) throws NoSuchElementException if set is empty -----------------
        System.out.println("last() : " + set.last());     // Sita

        // ----------------- Get the first element (getFirst()) - Java 21+ same as first() -----------------
        System.out.println("getFirst() : " + set.getFirst());   // Arun

        // ----------------- Get the last element (getLast()) - Java 21+ same as last() -----------------
        System.out.println("getLast() : " + set.getLast());     // Sita

        // ================= NAVIGATION METHODS (NavigableSet) - return null if there is no such element =================
        // ----------------- lower(e) -> greatest element STRICTLY LESS than e -----------------
        System.out.println("lower(\"Kavi\") : " + set.lower("Kavi"));       // Hari
        System.out.println("lower(\"Arun\") : " + set.lower("Arun"));       // null (nothing is less than the first element)

        // ----------------- floor(e) -> greatest element LESS THAN OR EQUAL to e -----------------
        System.out.println("floor(\"Kavi\") : " + set.floor("Kavi"));       // Kavi (present)
        System.out.println("floor(\"Mani\") : " + set.floor("Mani"));       // Kavi (greatest element up to Mani)

        // ----------------- ceiling(e) -> smallest element GREATER THAN OR EQUAL to e -----------------
        System.out.println("ceiling(\"Kavi\") : " + set.ceiling("Kavi"));   // Kavi (present)
        System.out.println("ceiling(\"Mani\") : " + set.ceiling("Mani"));   // Priya (smallest element from Mani)

        // ----------------- higher(e) -> smallest element STRICTLY GREATER than e -----------------
        System.out.println("higher(\"Kavi\") : " + set.higher("Kavi"));     // Priya
        System.out.println("higher(\"Sita\") : " + set.higher("Sita"));     // null (nothing is greater than the last element)

        // ================= SUB SETS (live VIEWS of the set, not copies) =================
        // ----------------- headSet(to) -> elements STRICTLY LESS than to. headSet(to, inclusive) -> choose whether to is included -----------------
        System.out.println("headSet(\"Kavi\") : " + set.headSet("Kavi"));              // [Arun, Divya, Hari]
        System.out.println("headSet(\"Kavi\", true) : " + set.headSet("Kavi", true));  // [Arun, Divya, Hari, Kavi]

        // ----------------- tailSet(from) -> elements GREATER THAN OR EQUAL to from. tailSet(from, inclusive) -> choose whether from is included -----------------
        System.out.println("tailSet(\"Kavi\") : " + set.tailSet("Kavi"));              // [Kavi, Priya, Ram, Sita]
        System.out.println("tailSet(\"Kavi\", false) : " + set.tailSet("Kavi", false)); // [Priya, Ram, Sita]

        // ----------------- subSet(from, to) -> from is included, to is NOT included. subSet(from, fromInclusive, to, toInclusive) -> choose both -----------------
        System.out.println("subSet(\"Divya\", \"Priya\") : " + set.subSet("Divya", "Priya"));                  // [Divya, Hari, Kavi]
        System.out.println("subSet(\"Divya\", false, \"Priya\", true) : " + set.subSet("Divya", false, "Priya", true));   // [Hari, Kavi, Priya]

        // ----------------- The view is LIVE: a change in the set shows in the view. Adding outside the range of the view gives IllegalArgumentException -----------------
        SortedSet<String> head = set.headSet("Kavi");
        System.out.println("head view : " + head);                      // [Arun, Divya, Hari]
        set.add("Anu");
        System.out.println("head view after set.add(\"Anu\") : " + head);   // [Anu, Arun, Divya, Hari]
        try
        {
            head.add("Zed");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("Adding outside the range of the view gives : " + e);
        }
        set.remove("Anu");

        // ================= REVERSE ORDER =================
        // ----------------- Reverse order view (descendingSet()) -----------------
        System.out.println("descendingSet() : " + set.descendingSet());   // [Sita, Ram, Priya, Kavi, Hari, Divya, Arun]

        // ----------------- Reverse order view (reversed()) - Java 21+ same as descendingSet() -----------------
        System.out.println("reversed() : " + set.reversed());

        // ----------------- Iterate in reverse order (descendingIterator()) -----------------
        System.out.println("Iterate in reverse order using descendingIterator() : ");
        Iterator<String> dit = set.descendingIterator();
        while(dit.hasNext())
        {
            System.out.println(dit.next());
        }

        // ----------------- Find which comparator is used (comparator()) returns null for natural order -----------------
        System.out.println("Comparator of set (null means natural order) : " + set.comparator());
        System.out.println("Is comparator given for c2 : " + (c2.comparator() != null));

        // ----------------- Checking whether element present in set (contains()) O(log n) -----------------
        System.out.println("Checking whether element present in set : " + set.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) subset check -----------------
        System.out.println("Checking whether all elements of other collection present : " + set.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) true if the other object is also a Set with the same elements, order does not matter -----------------
        TreeSet<String> same = new TreeSet<String>(set);
        HashSet<String> hsSame = new HashSet<String>(set);
        System.out.println("Check equals with another TreeSet (same elements) : " + set.equals(same));   // true
        System.out.println("Check equals with a HashSet (same elements) : " + set.equals(hsSame));       // true
        System.out.println("Check equals with a list (not a Set) : " + set.equals(list1));               // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + set.getClass());

        // ----------------- Find hashcode of set (hashCode()) sum of hash codes of all elements, so equal sets have equal hash codes -----------------
        System.out.println("Find hashcode of set : " + set.hashCode());
        System.out.println("Hashcode of same set : " + hsSame.hashCode());

        // ----------------- Find number of elements in set (size()) -----------------
        System.out.println("Find number of elements in set : " + set.size());   // 7

        // ----------------- Check whether set is empty (isEmpty()) -----------------
        System.out.println("Check whether set is empty : " + set.isEmpty());

        // ----------------- Remove given element (remove(Object)) returns true if it was present, false if not -----------------
        System.out.println("Remove given element : " + set.remove("Hari"));
        System.out.println("Remove same element again : " + set.remove("Hari"));
        System.out.println("Set after remove : " + set);   // [Arun, Divya, Kavi, Priya, Ram, Sita]

        // ----------------- Remove the first element and return it (pollFirst()) returns null if set is empty -----------------
        System.out.println("pollFirst() : " + set.pollFirst());   // Arun

        // ----------------- Remove the last element and return it (pollLast()) returns null if set is empty -----------------
        System.out.println("pollLast() : " + set.pollLast());     // Sita

        // ----------------- Remove the first element and return it (removeFirst()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("removeFirst() : " + set.removeFirst());   // Divya

        // ----------------- Remove the last element and return it (removeLast()) - Java 21+ throws NoSuchElementException if set is empty -----------------
        System.out.println("removeLast() : " + set.removeLast());     // Ram
        System.out.println("Set after poll and remove methods : " + set);   // [Kavi, Priya]

        // ----------------- Remove elements by condition (removeIf()) -----------------
        set.addAll(Arrays.asList("Anu", "Divya", "Hari", "Ram", "Rani", "Ravi"));
        System.out.println("Set before removeIf : " + set);   // [Anu, Divya, Hari, Kavi, Priya, Ram, Rani, Ravi]
        System.out.println("Remove names starting with R : " + set.removeIf(name -> name.startsWith("R")));   // removes Ram, Rani, Ravi
        System.out.println("Set after removeIf : " + set);    // [Anu, Divya, Hari, Kavi, Priya]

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

        // ----------------- Display elements using stream (follows sorted order) -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original set is not changed
        System.out.println("Names starting with H using stream() : ");
        set.stream().filter(n -> n.startsWith("H")).forEach(System.out::println);

        // ----------------- Count elements using stream -----------------
        System.out.println("Count of names using stream().count() : " + set.stream().count());

        // ----------------- Find size using spliterator (advanced, rarely used) -----------------
        System.out.println("spliterator().estimateSize() : " + set.spliterator().estimateSize());

        // ----------------- Iterate elements using iterator() in sorted order -----------------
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
        System.out.println("Set after removing Kavi using iterator remove() : " + set);   // [Anu, Divya, Hari, Priya]

        // ----------------- Copy set using constructor -----------------
        TreeSet<String> copy = new TreeSet<String>(set);
        System.out.println("Copy of set by constructor : " + copy);

        // ----------------- Copy set using clone() (needs a cast, shallow copy, keeps the comparator) -----------------
        TreeSet<String> cl = (TreeSet<String>)set.clone();
        System.out.println("Copy of TreeSet using clone() : " + cl);

        // ----------------- Remove all elements which are present in other collection (removeAll()) returns true if the set changed -----------------
        List<String> list2 = new ArrayList<String>();
        list2.add("Hari");
        list2.add("Priya");
        System.out.println("Remove all common elements with list2 : " + copy.removeAll(list2));
        System.out.println("Copy after removeAll : " + copy);   // [Anu, Divya]

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if the set changed -----------------
        System.out.println("Keep only common elements with list2 : " + set.retainAll(list2));
        System.out.println("Set after retainAll : " + set);     // [Hari, Priya]

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        set.forEach(x -> System.out.println(x));

        // ================= SortedSet and NavigableSet REFERENCES =================
        SortedSet<String> ss = new TreeSet<String>(list1);
        System.out.println("SortedSet reference : " + ss + ", first : " + ss.first() + ", last : " + ss.last() + ", headSet(\"Ram\") : " + ss.headSet("Ram"));
        NavigableSet<String> ns = new TreeSet<String>(list1);
        System.out.println("NavigableSet reference : floor(\"Ram\") : " + ns.floor("Ram") + ", higher(\"Ram\") : " + ns.higher("Ram") + ", descendingSet() : " + ns.descendingSet());

        // ================= OWN ORDER USING COMPARATOR =================
        // Natural order: capital letters come before small letters
        TreeSet<String> natural = new TreeSet<String>(Arrays.asList("ram", "Ram", "SITA", "arun"));
        System.out.println("Natural order : " + natural);   // [Ram, SITA, arun, ram]

        // Case insensitive order: "ram" and "Ram" compare as equal, so the second one is a duplicate
        TreeSet<String> ci = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        ci.add("ram");
        System.out.println("add(\"Ram\") returns (same as ram, ignoring case) : " + ci.add("Ram"));   // false
        ci.add("SITA");
        ci.add("arun");
        System.out.println("Case insensitive order : " + ci);   // [arun, ram, SITA]

        // Shortest name first: names of the same length are treated as DUPLICATES (compare returns 0)
        Comparator<String> byLength = Comparator.comparing(String::length);
        TreeSet<String> byLen = new TreeSet<String>(byLength);
        byLen.addAll(Arrays.asList("Ram", "Sita", "Divya", "Arun"));
        System.out.println("By length only (Arun is lost, same length as Sita) : " + byLen);   // [Ram, Sita, Divya]

        // Fix: compare by length first and then by name
        Comparator<String> byLengthThenName = byLength.thenComparing(Comparator.naturalOrder());
        TreeSet<String> byLen2 = new TreeSet<String>(byLengthThenName);
        byLen2.addAll(Arrays.asList("Ram", "Sita", "Divya", "Arun"));
        System.out.println("By length then name : " + byLen2);   // [Ram, Arun, Sita, Divya]

        // ================= CUSTOM CLASS: compareTo() decides the duplicates =================
        TreeSet<Student1> st1 = new TreeSet<Student1>();
        st1.add(new Student1("Ram", 80));
        st1.add(new Student1("Sita", 90));
        st1.add(new Student1("Arun", 80));
        System.out.println("compareTo() with marks only, size (Arun is lost, same marks as Ram) : " + st1.size());   // 2

        TreeSet<Student2> st2 = new TreeSet<Student2>();
        st2.add(new Student2("Ram", 80));
        st2.add(new Student2("Sita", 90));
        st2.add(new Student2("Arun", 80));
        System.out.println("compareTo() with marks then name, size : " + st2.size());   // 3
        System.out.println("First student in sorted order : " + st2.first().name);      // Arun (marks 80, name before Ram)

        // ================= SET OPERATIONS (union, intersection, difference, subset) - result is sorted =================
        TreeSet<Integer> a = new TreeSet<Integer>(Arrays.asList(4, 3, 2, 1));
        TreeSet<Integer> b = new TreeSet<Integer>(Arrays.asList(6, 5, 4, 3));
        System.out.println("Set a : " + a + ", Set b : " + b);   // [1, 2, 3, 4], [3, 4, 5, 6]

        // Union (all elements of both) -> addAll()
        TreeSet<Integer> union = new TreeSet<Integer>(a);
        union.addAll(b);
        System.out.println("Union (addAll) : " + union);                         // [1, 2, 3, 4, 5, 6]

        // Intersection (common elements) -> retainAll()
        TreeSet<Integer> intersection = new TreeSet<Integer>(a);
        intersection.retainAll(b);
        System.out.println("Intersection (retainAll) : " + intersection);        // [3, 4]

        // Difference (in a but not in b) -> removeAll()
        TreeSet<Integer> difference = new TreeSet<Integer>(a);
        difference.removeAll(b);
        System.out.println("Difference a - b (removeAll) : " + difference);      // [1, 2]

        // Subset check -> containsAll()
        System.out.println("Is {1, 2} a subset of a (containsAll) : " + a.containsAll(Arrays.asList(1, 2)));   // true

        // ================= REMOVE DUPLICATES FROM A LIST AND SORT IT =================
        List<String> withDuplicates = Arrays.asList("Sita", "Ram", "Arun", "Ram", "Sita");
        TreeSet<String> unique = new TreeSet<String>(withDuplicates);
        System.out.println("List with duplicates : " + withDuplicates);
        System.out.println("Unique sorted elements using TreeSet : " + unique);   // [Arun, Ram, Sita]

        // ================= NULL IS NOT ALLOWED with natural order (NullPointerException) =================
        TreeSet<String> nullSet = new TreeSet<String>();
        try
        {
            nullSet.add(null);
        }
        catch(NullPointerException e)
        {
            System.out.println("add(null) with natural order gives NullPointerException");
        }

        // null is possible only with a Comparator that handles null
        Comparator<String> nullSafe = Comparator.nullsFirst(Comparator.<String>naturalOrder());
        TreeSet<String> nullAllowed = new TreeSet<String>(nullSafe);
        nullAllowed.add("B");
        nullAllowed.add(null);
        nullAllowed.add("A");
        System.out.println("TreeSet with nullsFirst comparator : " + nullAllowed);   // [null, A, B]

        // ================= ELEMENTS MUST BE COMPARABLE and of the SAME TYPE (ClassCastException) =================
        TreeSet<Object> notComparable = new TreeSet<Object>();
        try
        {
            notComparable.add(new Object());
        }
        catch(ClassCastException e)
        {
            System.out.println("add(new Object()) gives ClassCastException (Object is not Comparable)");
        }

        TreeSet<Object> mixed = new TreeSet<Object>();
        mixed.add(10);
        try
        {
            mixed.add("Ram");
        }
        catch(ClassCastException e)
        {
            System.out.println("Adding a String to a set of Integers gives ClassCastException");
        }

        // ================= EMPTY SET =================
        TreeSet<String> empty = new TreeSet<String>();
        System.out.println("pollFirst() on empty set : " + empty.pollFirst());   // null
        System.out.println("floor(\"A\") on empty set : " + empty.floor("A"));     // null
        try
        {
            empty.first();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("first() on empty set gives : " + e);
        }
        try
        {
            empty.removeFirst();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("removeFirst() on empty set gives : " + e);
        }

        // ================= FAIL-FAST ITERATOR: changing the set while looping gives ConcurrentModificationException =================
        TreeSet<String> ff = new TreeSet<String>(Arrays.asList("A", "B", "C"));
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
        // set.get(0), set.indexOf("Ram"), set.set(0, "X"), set.sort(null), set.subList(0, 1) -> compile error, TreeSet is not a List
        // peek(), poll(), push(), pop() -> compile error, TreeSet is not a Queue or Deque

        // ----------------- Clear all elements in set (clear()) -----------------
        set.clear();
        System.out.println("Clear all elements in set : " + set);
    }
}