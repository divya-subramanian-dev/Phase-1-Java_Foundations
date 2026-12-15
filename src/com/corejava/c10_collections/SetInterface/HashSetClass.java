/*
HASHSET:-
-> HashSet stores UNIQUE elements. It does NOT allow duplicates
   Real life example: a list of student register numbers in a class. The same number cannot be added twice
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as a set within square brackets [2,3,4,5]
-> Class hierarchy: HashSet extends AbstractSet. It implements Set, Cloneable and Serializable
   Set extends Collection. Collection extends Iterable
   LinkedHashSet extends HashSet
-> It is available since Java 1.2 (package java.util)
-> HashSet is NOT a List, Queue or Deque. So it has no index methods and no first / last methods
-> We can create the object with Set, Collection or HashSet reference
   ex: Set<Integer> set = new HashSet<>();            -> Set + Collection methods
   ex: HashSet<Integer> set = new HashSet<>();        -> Set + Collection methods + clone()
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: Set<String> set = new HashSet<String>();
-> Must import java.util.HashSet and java.util.Set (and other classes/interfaces we use)
-> HashSet has 4 constructors (and 1 static method):
   HashSet()                                   -> initial capacity 16, load factor 0.75
   HashSet(int initialCapacity)                -> given initial capacity, load factor 0.75
   HashSet(int initialCapacity, float loadFactor) -> given initial capacity and given load factor
   HashSet(Collection c)                       -> copy elements from another collection (duplicates are removed)
   HashSet.newHashSet(int numElements)         -> (Java 19+) a set that can hold the given number of elements without resizing
   Capacity must not be negative and load factor must be more than 0, else IllegalArgumentException
-> Methods of HashSet class: add(), remove(), contains(), clear(), size(), isEmpty(), iterator(), clone(), spliterator(), toArray()
-> Methods from AbstractSet and Collection: addAll(), removeAll(), retainAll(), containsAll(), removeIf(), equals(), hashCode(), toString(), stream(), forEach()
-> Methods from Object: getClass() etc.
-> Methods NOT available in HashSet:
   get(index), set(index, e), indexOf(), sort(), subList(), listIterator()      (not a List)
   addFirst(), addLast(), getFirst(), getLast(), removeFirst(), removeLast(), reversed()    (not a List or Deque, HashSet has no first or last element)
   peek(), poll(), push(), pop()                                               (not a Queue or Deque)
   first(), last(), ceiling(), floor()                                         (only in TreeSet)
-> We can directly print the object: System.out.println(set);
-> It does NOT allow duplicate elements. add() returns false if the element is already present and the set does not change
-> It allows ONE null element
-> It does NOT follow insertion order. The order is decided by hash codes and the order can change when the set grows
   (If the order is needed, use LinkedHashSet for insertion order or TreeSet for sorted order)
-> It is NOT thread-safe
-> How duplicates are found: first by hashCode() and then by equals()
   For our own class we must override BOTH equals() and hashCode(), otherwise duplicates are not found
   Rule: if two objects are equal by equals(), they must give the same hashCode()
-> Set.equals(other) is true only if the other object is also a Set with the same elements. Order does not matter
   set.equals(list) is always false, because a List is not a Set
-> hashCode() of a set is the sum of the hash codes of its elements

INTERNAL STORAGE:-
 * 1. HashSet internally uses a HashMap.
 *    when create obj of -> HashSet<String> set = new HashSet<>();
 *    Internally: HashMap<String, Object> map = new HashMap<>();
 *    When we add an element: set.add("Ram");
 *    Internally: map.put("Ram", PRESENT);
 *    Key   = Ram (our element)
 *    Value = PRESENT (dummy object)
 *    Since HashMap does not allow duplicate keys, HashSet does not allow duplicate elements.

 * 2. TABLE AND BUCKETS
 * --------------------
 *  The table is created only when the first element is added.
 *  Default Capacity of table = 16
 *  TABLE
 *  0  1  2  3  4  5  6  7 ... 15
 *  Each location is called a BUCKET.
 
 * 3. NODE STRUCTURE(singly linkedlist)
 * -----------------
 * Every element in bucket is stored as a Node:
 * [ hash | key(element) | PRESENT | next ]

 * 4. ADDING AN ELEMENT
 * --------------------
 *  set.add("Ram");
 *  Assume Ram goes to Bucket 3.
 *  Bucket 3:
 *     [hash | Ram | PRESENT | null]
 *   next = null means no collision.

 * 5. COLLISION
 * ------------
    set.add("Arun");
    Assume Arun also goes to Bucket 3.
    Bucket 3:
 *     [Ram] ---> [Arun] ---> null
    This is called a COLLISION.
    next points to the next node in the same bucket.
 
 * 6. DUPLICATE CHECK
 * ------------------
 * set.add("Ram");
 * Java goes to Bucket 3 and checks:
 * Ram.equals(Ram)
 * Result = true
 * Element already exists.
 * add() returns false
 * 
 * 7. BUCKET INDEX CALCULATION
 * ---------------------------
 * index = (table.length - 1) & hash
 * Example:
 *     Capacity = 16
 *     index = 15 & hash
 *     hash("Ram") = 19
 *     hash("Arun") = 35
 *     15 & 19 = 3
 *     15 & 35 = 3
 *     Result:
 *     19 -> Bucket 3
 *     35 -> Bucket 3
 * Different hash values can still go to the same bucket and create a collision.

 * 8. LOAD FACTOR & THRESHOLD
 * --------------------------
 *    Capacity    = 16
 *    Load Factor = 0.75
 *
 *    Threshold = 16 * 0.75 = 12
 *
 *    Important:
 *    Threshold depends on NUMBER OF ELEMENTS, not the number of filled buckets.

 * 9. RESIZE
 * --------
 * capacity = 16
 * Load Factor = 0.75
 * Threshold = 16 * 0.75 = 12
 * Elements 1 to 12 -> No resize
 * When 13th element is added:
 *      Size = 13
 *      Size > Threshold (12)
 *  Resize happens:
 *     16 -> 32
 *  New Threshold:
 *      32 * 0.75 = 24
 *  Next:
 *      32 -> 64 -> 128 -> ...  

 * 10. CONTAINS()
 * --------------
    set.contains("Arun");
    Java calculates index of Arun's bucket and searches only inside that bucket.
    Bucket 3:
        Ram] ---> [Arun]
    Very fast lookup.
 
 * 11. NULL STORAGE
 * ----------------
    set.add(null);
    null hash is treated as 0.
    Stored in Bucket 0.
    Only one null is allowed.

* 12. Red black Tree Storage
  --------------------------
  when collision channing reachs 8 nodes or Table size >= 64 then that nodes created as Red black tree structure
  then searching elements in that RBT is taking more time
  Example:
  bucket 3 
    A -> B -> C -> D -> E -> F -> G -> H
  Java converts it into a Red-Black Tree:
          D
        /   \
       B     F
      / \   / \
     A   C E   G
                \
                 H
 
 * 13. FINAL MEMORY PICTURE
 * ------------------------
 *    HashSet
 *       |
 *       v
 *    HashMap
 *       |
 *       v
 *    TABLE
 *    0 -> null
 *    1 -> [Sita]
 *    2 -> null
 *    3 -> [Ram] -> [Arun]
 *    4 -> null
 *    5 -> [John]
 *    6 -> null
 *    7 -> [Mohan]
 *    ...
 *    Each node:
 *    [hash | key(element) | PRESENT | next]

OPERATIONS (time):-
-> add(), remove(), contains()                  -> O(1) on average (O(log n) in the worst case)
-> size(), isEmpty()                            -> O(1)
-> iteration, toArray(), forEach(), clear()     -> O(capacity + size)
-> addAll(), removeAll(), retainAll(), containsAll() -> depends on the sizes of the collections
   (removeAll() is slow when the argument is a List, because it uses List.contains(). Use a Set as the argument)

SET OPERATIONS:-
-> Union (all elements of both)          -> a.addAll(b)
-> Intersection (common elements)        -> a.retainAll(b)
-> Difference (in a but not in b)        -> a.removeAll(b)
-> Subset check (all of b are in a)      -> a.containsAll(b)
   (These methods change set a. Make a copy first: new HashSet<>(a))

ITERATION:-
-> for-each loop, iterator(), forEach(), stream() all work. The order is not insertion order
-> No listIterator() and no descendingIterator() (not a List, not a Deque)
-> The iterator is FAIL-FAST. Changing the set while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove() or removeIf()

REAL TIME USES:-
-> Remove duplicates from a list: new HashSet<>(list)
-> Fast check "is this element present" (contains is O(1))
-> Unique ids, unique email ids, unique words
-> Visited nodes in graph or tree traversal
-> Find common elements, difference or union of two groups of data
-> Count distinct elements
-> Finding duplicates in data (add() returns false for a duplicate)

ADVANTAGE:-
-> No duplicates, so the data is always unique
-> add(), remove() and contains() are very fast, O(1) on average
-> Not fixed size, grows automatically
-> Allows one null element
-> Good for set operations (union, intersection, difference)
-> Gives the best speed among the sets (HashSet, LinkedHashSet, TreeSet)

DISADVANTAGE:-
-> No order. It does not keep insertion order and it is not sorted
-> No access by index and no first or last element
-> More memory than ArrayList, because each element needs a node object and the table has empty buckets
-> Needs correct equals() and hashCode() in our own classes
-> Resizing is slow for a big set (rehash of all elements)
-> Iteration is slower than ArrayList
-> Changing a mutable element after adding it can break contains() and remove()
-> Not thread-safe
-> Iterator is fail-fast

NOTE:-
-> For insertion order use LinkedHashSet. For sorted order use TreeSet (no null allowed in TreeSet)
-> For a thread-safe set use Collections.synchronizedSet(new HashSet<>()), ConcurrentHashMap.newKeySet() or CopyOnWriteArraySet
-> Set.of(...) gives an immutable set. It does not allow null or duplicates (a duplicate gives IllegalArgumentException)
-> Use a Set as the argument of removeAll(), retainAll() and containsAll() for better speed
-> Methods that are available in Object class, Iterable interface, Collection interface and Set interface all work in HashSet class
*/
package com.corejava.c10_collections.SetInterface;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.ConcurrentModificationException;

public class HashSetClass
{
    // Class WITHOUT equals() and hashCode() -> HashSet cannot find duplicates (uses object address)
    static class Student1
    {
        String name;

        Student1(String name)
        {
            this.name = name;
        }
    }

    // Class WITH equals() and hashCode() -> HashSet finds duplicates by name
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

        // ----------------- HashSet constructors (4) + 1 static method -----------------
        // HashSet is built on a HashMap inside. Default initial capacity is 16 and default load factor is 0.75
        // The table is created only on the first add(). There is no capacity() method to see the capacity
        // Use Set reference to get Set + Collection methods. clone() needs the HashSet reference
        // The order of elements is decided by hash codes, NOT by insertion order. So your output order may differ

        // 1) HashSet() -> initial capacity 16, load factor 0.75
        Set<String> s = new HashSet<String>();
        System.out.println("HashSet() -> size : " + s.size());

        // 2) HashSet(int initialCapacity) -> given initial capacity (table size becomes the next power of 2, so 20 becomes 32)
        Set<String> s1 = new HashSet<String>(20);
        System.out.println("HashSet(20) -> size : " + s1.size());

        // 3) HashSet(int initialCapacity, float loadFactor) -> table grows when elements > capacity * loadFactor
        Set<String> s2 = new HashSet<String>(16, 0.5f);
        for(int i = 1; i <= 6; i++)
        {
            s2.add("N" + i);
        }
        System.out.println("HashSet(16, 0.5f) after adding 6 elements : " + s2 + ", size : " + s2.size());

        // 4) HashSet(Collection c) -> copy elements of another collection (duplicates are removed)
        Set<String> s3 = new HashSet<String>(list1);
        System.out.println("HashSet(Collection) : " + s3);

        // 5) HashSet.newHashSet(int numElements) -> Java 19+, a set that can hold the given number of elements without resizing
        Set<String> s4 = HashSet.newHashSet(10);
        System.out.println("HashSet.newHashSet(10) -> size : " + s4.size());

        try
        {
            new HashSet<String>(-1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("HashSet(-1) gives : " + e);
        }

        // ----------------- Main set for operations -----------------
        Set<String> set = new HashSet<String>();

        // ----------------- Add element to hashset (add()) returns true if added, false if the element is already present -----------------
        System.out.println("add(\"Ram\") returns : " + set.add("Ram"));
        set.add("Sita");
        set.add("Arun");
        set.add("Divya");
        System.out.println("add(\"Ram\") again returns (duplicate) : " + set.add("Ram"));
        set.add("Kavi");
        System.out.println("Set elements (no duplicates, order not guaranteed) : " + set);

        // ----------------- Add all elements of another collection (addAll()) returns true if the set changed -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        System.out.println("addAll() returns : " + set.addAll(extra));
        System.out.println("addAll() of same elements again returns : " + set.addAll(extra));   // false
        System.out.println("Add all elements of another collection : " + set);

        // ----------------- Display hashset elements using enhanced for loop(one by one) -----------------
        System.out.println("Set elements display one by one using enhanced for loop : ");
        for(String name : set)
        {
            System.out.println(name);
        }

        // ----------------- Checking whether element present in set (contains()) fast, O(1) on average -----------------
        System.out.println("Checking whether element present in set : " + set.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) subset check -----------------
        System.out.println("Checking whether all elements of other collection present : " + set.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) true only if the other object is also a Set with the same elements, order does not matter -----------------
        Set<String> same = new HashSet<String>(set);
        System.out.println("Check equals with another set (same elements) : " + set.equals(same));   // true
        System.out.println("Check equals with a list (not a Set) : " + set.equals(list1));           // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + set.getClass());

        // ----------------- Find hashcode of set (hashCode()) sum of hash codes of all elements, so equal sets have equal hash codes -----------------
        System.out.println("Find hashcode of set : " + set.hashCode());
        System.out.println("Hashcode of same set : " + same.hashCode());

        // ----------------- Find number of elements in set (size()) -----------------
        System.out.println("Find number of elements in set : " + set.size());

        // ----------------- Check whether set is empty (isEmpty()) -----------------
        System.out.println("Check whether set is empty : " + set.isEmpty());

        // ----------------- Remove given element (remove(Object)) returns true if it was present, false if not -----------------
        System.out.println("Remove given element : " + set.remove("Hari"));
        System.out.println("Remove same element again : " + set.remove("Hari"));

        // ----------------- Remove elements by condition (removeIf()) -----------------
        set.add("Ravi");
        set.add("Rani");
        System.out.println("Set before removeIf : " + set);
        System.out.println("Remove names starting with R : " + set.removeIf(name -> name.startsWith("R")));   // removes Ram, Ravi, Rani
        System.out.println("Set after removeIf : " + set);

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

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original set is not changed
        System.out.println("Names starting with K using stream() : ");
        set.stream().filter(n -> n.startsWith("K")).forEach(System.out::println);

        // ----------------- Count elements using stream -----------------
        System.out.println("Count of names using stream().count() : " + set.stream().count());

        // ----------------- Find size using spliterator (advanced, rarely used) -----------------
        System.out.println("spliterator().estimateSize() : " + set.spliterator().estimateSize());

        // ----------------- Iterate elements using iterator() order is not insertion order -----------------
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
        System.out.println("Set after removing Kavi using iterator remove() : " + set);

        // ----------------- Copy set using constructor (works with Set reference) -----------------
        Set<String> copy = new HashSet<String>(set);
        System.out.println("Copy of set by constructor : " + copy);

        // ----------------- Copy set using clone() (works only with HashSet reference, needs a cast, shallow copy) -----------------
        HashSet<String> hs = new HashSet<String>(set);
        HashSet<String> cl = (HashSet<String>)hs.clone();
        System.out.println("Copy of HashSet using clone() : " + cl);

        // ----------------- Remove all elements which are present in other collection (removeAll()) returns true if the set changed Difference -----------------
        System.out.println("Remove all common elements with list1 : " + copy.removeAll(list1));
        System.out.println("Copy after removeAll : " + copy);

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if the set changed - intersection -----------------
        System.out.println("Keep only common elements with list1 : " + set.retainAll(list1));
        System.out.println("Set after retainAll : " + set);

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        set.forEach(x -> System.out.println(x));

        // ================= SET OPERATIONS (union, intersection, difference, subset) =================
        Set<Integer> a = new HashSet<Integer>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> b = new HashSet<Integer>(Arrays.asList(3, 4, 5, 6));
        System.out.println("Set a : " + a + ", Set b : " + b);

        // Union (all elements of both) -> addAll()
        Set<Integer> union = new HashSet<Integer>(a);
        union.addAll(b);
        System.out.println("Union (addAll) : " + union);                    // 1, 2, 3, 4, 5, 6

        // Intersection (common elements) -> retainAll()
        Set<Integer> intersection = new HashSet<Integer>(a);
        intersection.retainAll(b);
        System.out.println("Intersection (retainAll) : " + intersection);   // 3, 4

        // Difference (in a but not in b) -> removeAll()
        Set<Integer> difference = new HashSet<Integer>(a);
        difference.removeAll(b);
        System.out.println("Difference a - b (removeAll) : " + difference);   // 1, 2

        // Subset check -> containsAll()
        System.out.println("Is {1, 2} a subset of a (containsAll) : " + a.containsAll(Arrays.asList(1, 2)));   // true

        // ================= REMOVE DUPLICATES FROM A LIST =================
        List<String> withDuplicates = Arrays.asList("A", "B", "A", "C", "B");
        Set<String> unique = new HashSet<String>(withDuplicates);
        System.out.println("List with duplicates : " + withDuplicates);
        System.out.println("Unique elements using HashSet (order not kept) : " + unique);

        // ================= NULL IS ALLOWED (only one null) =================
        Set<String> nullSet = new HashSet<String>();
        System.out.println("add(null) returns : " + nullSet.add(null));
        System.out.println("add(null) again returns : " + nullSet.add(null));
        System.out.println("contains(null) : " + nullSet.contains(null));
        System.out.println("Set with null : " + nullSet + ", size : " + nullSet.size());

        // ================= CUSTOM CLASS: equals() and hashCode() are needed to find duplicates =================
        Set<Student1> sp1 = new HashSet<Student1>();
        sp1.add(new Student1("Ram"));
        sp1.add(new Student1("Ram"));
        System.out.println("Set of class WITHOUT equals() and hashCode(), size : " + sp1.size());   // 2 (duplicate not found)

        Set<Student2> sp2 = new HashSet<Student2>();
        sp2.add(new Student2("Ram"));
        sp2.add(new Student2("Ram"));
        System.out.println("Set of class WITH equals() and hashCode(), size : " + sp2.size());      // 1 (duplicate found)

        // ================= FAIL-FAST ITERATOR: changing the set while looping gives ConcurrentModificationException =================
        Set<String> ff = new HashSet<String>(Arrays.asList("A", "B", "C"));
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
        // set.get(0), set.indexOf("Ram"), set.getFirst(), set.addFirst("X"), set.sort(null), set.subList(0, 1) -> compile error, HashSet is not a List
        // peek(), poll(), push(), pop() -> compile error, HashSet is not a Queue or Deque

        // ----------------- Clear all elements in set (clear()) -----------------
        set.clear();
        System.out.println("Clear all elements in set : " + set);
    }
}