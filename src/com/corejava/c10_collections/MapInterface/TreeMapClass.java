/*
TREEMAP:-
-> TreeMap stores KEY - VALUE pairs SORTED BY KEY. Keys are UNIQUE. Values can repeat
   Real life example: a dictionary. Each word is written once, and always in alphabetical order, with its meaning
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as pairs within curly brackets {Arun=75, Ram=80}. The pairs are always in the sorted order of the keys
-> Class hierarchy: TreeMap extends AbstractMap. It implements NavigableMap, Cloneable and Serializable
   NavigableMap extends SortedMap. SortedMap extends Map. From Java 21 SortedMap also extends SequencedMap
   Map does NOT extend Collection or Iterable
-> It is available since Java 1.2 (package java.util). The navigation methods (floorKey, ceilingKey etc.) are available since Java 1.6
-> TreeMap is NOT a Collection, List or Set. So it has no add(), contains(), get(index)
-> TreeMap is NOT a HashMap. We cannot create it with a HashMap reference
-> We can create the object with Map, SortedMap, NavigableMap, SequencedMap (Java 21+) or TreeMap reference
   ex: Map<String, Integer> map = new TreeMap<>();                      -> only Map methods
   ex: SortedMap<String, Integer> map = new TreeMap<>();                -> Map + SortedMap methods (firstKey, lastKey, headMap, tailMap, subMap, comparator)
   ex: NavigableMap<String, Integer> map = new TreeMap<>();             -> Map + SortedMap + NavigableMap methods (floorKey, ceilingKey, higherKey, lowerKey, pollFirstEntry, descendingMap etc.)
   ex: TreeMap<String, Integer> map = new TreeMap<>();                  -> all methods, including clone()
-> The reference decides which methods we can use. The object is always a TreeMap
-> Mention the datatype of key and value while creating the object (generics), otherwise they are treated as Object type
   ex: TreeMap<String, Integer> map = new TreeMap<String, Integer>();
-> Must import java.util.TreeMap and java.util.Map (and other classes/interfaces we use)
-> TreeMap has 4 constructors:
   TreeMap()                     -> natural order of keys (smallest first)
   TreeMap(Comparator c)         -> our own order of keys
   TreeMap(Map m)                -> copy all entries of another map, sorted in natural order of keys
   TreeMap(SortedMap m)          -> copy all entries AND the order (comparator) of the SortedMap
   There is no capacity and no load factor in TreeMap
   Note: new TreeMap<>(map) uses natural order even if the map is a SortedMap, when the reference type is Map
-> Methods of Map interface that also work here:
   Add / change : put(), putAll(), putIfAbsent(), replace(key, value), replace(key, oldValue, newValue), replaceAll()
   Read         : get(), getOrDefault(), containsKey(), containsValue(), size(), isEmpty()
   Remove       : remove(key), remove(key, value), clear()
   Views        : keySet(), values(), entrySet() (in key order)
   Functions    : computeIfAbsent(), computeIfPresent(), compute(), merge(), forEach()
   Other        : equals(), hashCode(), toString(), clone()
-> Methods of SortedMap:
   comparator()             -> returns the Comparator used, or null for natural order
   firstKey() / lastKey()   -> smallest / biggest key. Throw NoSuchElementException if the map is empty
   headMap(toKey)           -> entries whose key is STRICTLY LESS than toKey (a view)
   tailMap(fromKey)         -> entries whose key is GREATER THAN OR EQUAL to fromKey (a view)
   subMap(fromKey, toKey)   -> from is included, to is NOT included (a view)
-> Methods of NavigableMap (they return null if there is no such key or entry):
   lowerKey(k)    / lowerEntry(k)     -> greatest key STRICTLY LESS than k
   floorKey(k)    / floorEntry(k)     -> greatest key LESS THAN OR EQUAL to k
   ceilingKey(k)  / ceilingEntry(k)   -> smallest key GREATER THAN OR EQUAL to k
   higherKey(k)   / higherEntry(k)    -> smallest key STRICTLY GREATER than k
   firstEntry() / lastEntry()         -> smallest / biggest entry, or null if the map is empty
   pollFirstEntry() / pollLastEntry() -> remove and return the smallest / biggest entry, or null if the map is empty
   headMap(to, inclusive), tailMap(from, inclusive), subMap(from, fromInclusive, to, toInclusive) -> choose whether the ends are included
   descendingMap()        -> reverse order view of the map
   navigableKeySet()      -> keys in ascending order (a view)
   descendingKeySet()     -> keys in descending order (a view)
   firstEntry(), lastEntry(), pollFirstEntry(), pollLastEntry() and the lower/floor/ceiling/higher Entry methods give unmodifiable COPIES of the entry. setValue() on them is not supported
-> Sequenced methods (Java 21+):
   reversed()                 -> reverse order view (same as descendingMap())
   putFirst(k, v) and putLast(k, v) -> NOT supported. They throw UnsupportedOperationException, because the position is decided by the key order
-> Methods NOT available in TreeMap:
   add(), contains(), get(index), indexOf(), sort(), subList(), iterator()     (not a Collection or List. Use keySet(), values() or entrySet() for looping)
-> We can directly print the object: System.out.println(map);
-> Keys are unique. put() with an existing key does NOT add a new entry. It REPLACES the value and returns the old value (and the OLD key object stays)
-> It does NOT allow a null key with natural order. put(null, v), get(null), containsKey(null) and remove(null) throw NullPointerException
   A null key is possible only with a Comparator that handles null, for example Comparator.nullsFirst(Comparator.naturalOrder())
-> It allows null VALUES
-> It follows SORTED order of keys
-> It is NOT thread-safe
-> Natural order: Integer smallest first, String dictionary order (capital letters come before small letters), Double smallest first
-> The keys must be COMPARABLE (the class implements Comparable) and of the SAME type. Otherwise ClassCastException
   Or we give a Comparator in the constructor
-> How the same key is found: by compareTo() or compare() returning 0. NOT by equals() and hashCode()
   So two different key objects that compare as 0 are the SAME key. put() with the second one only replaces the value and the first key object stays
   EX: new TreeMap<>(Comparator.comparing(String::length)): put("Sita", 2) and then put("Arun", 3) gives {Sita=3}
   Rule: compareTo() should be consistent with equals(), otherwise the map does not follow the Map rules
-> Comparator rule: compare(a, b) negative -> a comes first, positive -> b comes first, 0 -> the same key
   Biggest first:            new TreeMap<>(Collections.reverseOrder())
   Ignore case:              new TreeMap<>(String.CASE_INSENSITIVE_ORDER)
   Length then name:         new TreeMap<>(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()))
-> equals(): true if the other object is also a Map with the same entries. Order does not matter. A TreeMap can be equal to a HashMap
-> hashCode(): sum of the hash codes of all entries

NAVIGATION EXAMPLE:-
   map = {10=A, 20=B, 30=C, 40=D}
   lowerKey(20) -> 10        floorKey(20) -> 20        floorKey(25) -> 20
   ceilingKey(20) -> 20      ceilingKey(25) -> 30      higherKey(20) -> 30
   lowerKey(10) -> null      higherKey(40) -> null
   firstKey() -> 10          lastKey() -> 40
   headMap(30) -> {10=A, 20=B}       tailMap(30) -> {30=C, 40=D}       subMap(20, 40) -> {20=B, 30=C}
-> headMap, tailMap, subMap, descendingMap, keySet, values and entrySet are live VIEWS, not copies
   A change in the map shows in the view, and a change through the view changes the map
   Adding a key outside the range of a sub map view gives IllegalArgumentException
   These methods return a NEW view. They do not change the original map

TREEMAP INTERNAL STORAGE
------------------------
TreeMap does NOT use buckets, hashing, linked lists or arrays like HashMap.
TreeMap internally stores data in a Red-Black Tree (Self-Balancing BST).

EXAMPLE
-------
map.put(50, "Ram");
map.put(20, "Sita");
map.put(70, "Arun");
map.put(10, "John");
map.put(30, "Mohan");

INTERNAL TREE STRUCTURE
-----------------------
                 50
                /  \
              20    70
             /  \
           10   30

Each node stores:
    [ key | value | left | right | parent | color ]

NODE STRUCTURE
------------
key    = map key
value  = mapped value
left   = left child
right  = right child
parent = parent node
color  = RED or BLACK

EXAMPLE NODE
------------
   [50 | "Ram" | left | right | null | BLACK]
 BST RULE
 --------
 Left Child  < Parent
 Right Child > Parent
 Example:
                 50
                /  \
              20    70
 Here:
 20 < 50 < 70

 ADDING AN ELEMENT
 -----------------
 map.put(40, "Kiran");
 Comparison:
 40 < 50  -> Go Left
 40 > 20  -> Go Right
 40 > 30  -> Go Right
 Insert:
                 50
                /  \
              20    70
             /  \
           10   30
                  \
                  40

 RED-BLACK BALANCING
 -------------------
 After insertion, TreeMap may:
 1. Change colors (Red/Black)
 2. Perform Left Rotation
 3. Perform Right Rotation
 to keep the tree balanced.

 Example:
 Before Balancing:
 10
   \
    20
      \
       30
 After Balancing:

       20(B)
      /    \
   10(R)  30(R)

 DUPLICATE KEY
 -------------
 map.put(50, "New Value");
 Key already exists.
 Only the value is updated.

 Before:
 50 -> "Ram"
 After:
 50 -> "New Value"
 No new node is created.

 SEARCH
 ------
 map.get(30);
                 50
                /
              20
                \
                 30

 Search Path:
 30 < 50 -> Left
 30 > 20 -> Right
 Found

 SORTING
 -------
 TreeMap always keeps keys sorted.

 Example:
 map.put(50,"A");
 map.put(10,"B");
 map.put(70,"C");
 map.put(20,"D");
 Iteration:
 10=B
 20=D
 50=A
 70=C
 Output is always sorted by key.

 PERFORMANCE
 -----------
 put()         -> O(log n)
 get()         -> O(log n)
 remove()      -> O(log n)
 containsKey() -> O(log n)

 FINAL MEMORY PICTURE
 --------------------
 TreeMap
    |
    v
               [50,Ram]
               /      \
       [20,Sita]    [70,Arun]
         /    \
 [10,John] [30,Mohan]


OPERATIONS (time):-
-> put(), get(), remove(), containsKey(), getOrDefault(), putIfAbsent(), compute methods, merge() -> O(log n)
-> firstKey(), lastKey(), firstEntry(), lastEntry(), pollFirstEntry(), pollLastEntry(), floorKey(), ceilingKey(), higherKey(), lowerKey() -> O(log n)
-> headMap(), tailMap(), subMap(), descendingMap(), reversed()   -> O(1) to create the view
-> containsValue()                                  -> O(n)
-> size(), isEmpty()                                -> O(1) for the full map (size() of a sub map view can be O(n))
-> looping, forEach(), toString()                   -> O(n)

ITERATION:-
-> TreeMap is not Iterable. We cannot use for-each on the map itself. Use one of these (all in SORTED ORDER of keys):
   for(String key : map.keySet())                          -> only keys
   for(Integer value : map.values())                       -> only values
   for(Map.Entry<String, Integer> en : map.entrySet())     -> key and value together (best way)
   map.forEach((k, v) -> ...)                              -> key and value with a lambda
-> For the reverse order use map.descendingMap() or map.reversed() (Java 21+)
-> The iterator is FAIL-FAST. Adding or removing entries while looping (not through the iterator) gives ConcurrentModificationException
-> To remove while looping, use iterator().remove(), entrySet().removeIf(), keySet().removeIf() or values().removeIf()

REAL TIME USES:-
-> Sorted data by key: dictionary, sorted report by name or date, word count in alphabetical order
-> Range queries: all entries between 2 keys (subMap), above a key (tailMap), below a key (headMap)
-> Find the nearest key: grade for a mark (floorEntry), the next date or time slot (ceilingKey), price slabs and tax slabs
   EX: grades = {0=F, 50=D, 60=C, 70=B, 80=A, 90=S}. grades.floorEntry(85).getValue() -> A
-> Time series data and event scheduling: pollFirstEntry() gives the earliest event
-> Auto complete: all words starting with a prefix using subMap(prefix, prefix + Character.MAX_VALUE)
-> First and last (smallest and biggest) key quickly: firstKey(), lastKey()
-> Group data and keep the groups sorted: map.computeIfAbsent(key, k -> new ArrayList<>()).add(item)

ADVANTAGE:-
-> Keys are always sorted and unique
-> Navigation methods (floorKey, ceilingKey, higherKey, lowerKey) and range views (headMap, tailMap, subMap) that HashMap and LinkedHashMap do not have
-> put(), get() and remove() are O(log n), which is guaranteed even in the worst case
-> We can change the order of the keys easily using a Comparator
-> Not fixed size, grows automatically
-> Smallest and biggest keys are available quickly
-> No hashCode() is needed in the key class

DISADVANTAGE:-
-> Slower than HashMap and LinkedHashMap (O(log n) instead of O(1))
-> No null key with natural order
-> Keys must be Comparable (or a Comparator is needed) and of the same type
-> The same key is decided by compareTo(), so a wrong compareTo() or Comparator silently replaces values and loses keys
-> More memory than HashMap (a node object with 3 references, key, value and color for each entry)
-> No access by index
-> putFirst() and putLast() are not supported
-> Changing a mutable key after using it breaks get() and remove()
-> Not thread-safe
-> Iterator is fail-fast

NOTE:-
-> Use TreeMap when we need the keys sorted, or range and nearest key queries. Use HashMap when the order is not needed (faster). Use LinkedHashMap for insertion order
-> For a thread-safe sorted map use ConcurrentSkipListMap or Collections.synchronizedSortedMap(new TreeMap<>())
-> To see all methods we must use the TreeMap or NavigableMap reference. The SortedMap reference hides floorKey, ceilingKey, higherKey, lowerKey, pollFirstEntry, pollLastEntry, descendingMap and clone()
-> To sort a HashMap by key, copy it: new TreeMap<>(hashMap). To sort by VALUE, TreeMap cannot do it. Sort the entries with a stream: map.entrySet().stream().sorted(Map.Entry.comparingByValue())
-> To avoid losing keys in a Comparator, compare by every field that makes the keys different (use thenComparing())
-> Make the key class implement Comparable, or give a Comparator in the constructor
-> If the sorted order is only needed once, it can be faster to put the data in a HashMap and sort the keys only when needed
-> Use entrySet() for looping when both key and value are needed. Do not call get() inside a keySet() loop
-> Methods that are available in Object class, Map interface, SortedMap interface and NavigableMap interface all work in TreeMap class 
*/

package com.corejava.c10_collections.MapInterface;
import java.util.TreeMap;
import java.util.SortedMap;
import java.util.NavigableMap;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;

public class TreeMapClass
{
    // compareTo() uses only marks -> two students with the same marks are treated as the SAME KEY (compareTo returns 0)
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

    // compareTo() uses marks first and then name -> students with the same marks are DIFFERENT keys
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
        // ----------------- TreeMap constructors (4) -----------------
        // TreeMap stores KEY - VALUE pairs SORTED BY KEY in a red-black tree. There is no capacity and no load factor
        // Natural order: String A to Z (capital letters before small letters), Integer smallest first
        // Use TreeMap reference to get everything (Map, SortedMap, NavigableMap, clone() and the Java 21 sequenced methods)
        // With SortedMap reference the NavigableMap methods (floorKey, ceilingKey, pollFirstEntry, descendingMap etc.) and clone() are hidden

        // 1) TreeMap() -> natural order of keys
        TreeMap<String, Integer> m1 = new TreeMap<String, Integer>();
        System.out.println("TreeMap() -> " + m1);

        // 2) TreeMap(Comparator c) -> our own order of keys. Collections.reverseOrder() gives biggest first (Z to A)
        TreeMap<String, Integer> c2 = new TreeMap<String, Integer>(Collections.reverseOrder());
        c2.put("Ram", 80);
        c2.put("Sita", 90);
        c2.put("Arun", 75);
        System.out.println("TreeMap(Comparator) : " + c2);   // {Sita=90, Ram=80, Arun=75}

        // 3) TreeMap(Map m) -> copy all entries of another map, sorted in natural order of keys
        Map<String, Integer> src = new HashMap<String, Integer>();
        src.put("Ram", 80);
        src.put("Sita", 90);
        src.put("Arun", 75);
        TreeMap<String, Integer> c3 = new TreeMap<String, Integer>(src);
        System.out.println("TreeMap(Map) : " + c3);   // {Arun=75, Ram=80, Sita=90}

        // 4) TreeMap(SortedMap m) -> copy all entries AND the order (comparator) of the SortedMap
        TreeMap<String, Integer> c4 = new TreeMap<String, Integer>(c2);
        System.out.println("TreeMap(SortedMap) keeps the order of c2 : " + c4);   // {Sita=90, Ram=80, Arun=75}

        // Same map through a Map reference -> the Map constructor is used, so natural order is used
        Map<String, Integer> asMap = c2;
        TreeMap<String, Integer> c5 = new TreeMap<String, Integer>(asMap);
        System.out.println("TreeMap(Map) with a Map reference uses natural order : " + c5);   // {Arun=75, Ram=80, Sita=90}

        // ----------------- Main map for operations (key = name, value = marks) -----------------
        TreeMap<String, Integer> map = new TreeMap<String, Integer>();

        // ----------------- Add entry (put()) returns the OLD value of the key, or null if the key is new. The map is sorted by key after every put -----------------
        System.out.println("put(\"Ram\", 80) returns : " + map.put("Ram", 80));   // null
        map.put("Sita", 90);
        map.put("Arun", 75);
        map.put("Divya", 88);
        map.put("Kavi", 65);
        System.out.println("Map entries (sorted by key) : " + map);   // {Arun=75, Divya=88, Kavi=65, Ram=80, Sita=90}

        // ----------------- put() with an existing key REPLACES the value and returns the old value. Keys are never duplicated -----------------
        System.out.println("put(\"Ram\", 82) returns old value : " + map.put("Ram", 82));   // 80

        // ----------------- Add all entries of another map (putAll()) -----------------
        Map<String, Integer> extra = new HashMap<String, Integer>();
        extra.put("Priya", 85);
        extra.put("Hari", 70);
        map.putAll(extra);
        System.out.println("After putAll() : " + map);   // {Arun=75, Divya=88, Hari=70, Kavi=65, Priya=85, Ram=82, Sita=90}

        // ----------------- Add entry only if the key is absent (putIfAbsent()) returns the existing value, or null if it added the entry -----------------
        System.out.println("putIfAbsent(\"Ram\", 50) returns : " + map.putIfAbsent("Ram", 50));     // 82, not changed
        System.out.println("putIfAbsent(\"Mani\", 60) returns : " + map.putIfAbsent("Mani", 60));   // null, Mani is added
        System.out.println("After putIfAbsent() : " + map);   // {Arun=75, Divya=88, Hari=70, Kavi=65, Mani=60, Priya=85, Ram=82, Sita=90}

        // ----------------- putFirst() and putLast() are NOT supported in TreeMap (Java 21+), the position is decided by the key order -----------------
        try
        {
            map.putFirst("Anu", 55);
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("putFirst() gives : " + e);
        }
        try
        {
            map.putLast("Zed", 1);
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("putLast() gives : " + e);
        }

        // ----------------- Display map entries using enhanced for loop on entrySet() in sorted order of keys -----------------
        System.out.println("Map entries display one by one using entrySet() : ");
        for(Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // ----------------- Display only keys (keySet()) and only values (values()) in key order -----------------
        System.out.println("keySet() : " + map.keySet());
        System.out.println("values() : " + map.values());
        System.out.println("entrySet() : " + map.entrySet());

        // ----------------- Get the first (smallest) key (firstKey()) and the last (biggest) key (lastKey()) throw NoSuchElementException if the map is empty -----------------
        System.out.println("firstKey() : " + map.firstKey());   // Arun
        System.out.println("lastKey() : " + map.lastKey());     // Sita

        // ----------------- Get the first entry (firstEntry()) and the last entry (lastEntry()) return null if the map is empty. They are snapshots (copies) -----------------
        System.out.println("firstEntry() : " + map.firstEntry());   // Arun=75
        System.out.println("lastEntry() : " + map.lastEntry());     // Sita=90
        try
        {
            map.firstEntry().setValue(1);
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("setValue() on firstEntry() gives : " + e);
        }

        // ================= NAVIGATION METHODS (NavigableMap) - return null if there is no such key =================
        // Keys now : [Arun, Divya, Hari, Kavi, Mani, Priya, Ram, Sita]
        // ----------------- lowerKey(k) -> greatest key STRICTLY LESS than k -----------------
        System.out.println("lowerKey(\"Kavi\") : " + map.lowerKey("Kavi"));       // Hari
        System.out.println("lowerKey(\"Arun\") : " + map.lowerKey("Arun"));       // null (nothing is less than the first key)

        // ----------------- floorKey(k) -> greatest key LESS THAN OR EQUAL to k -----------------
        System.out.println("floorKey(\"Kavi\") : " + map.floorKey("Kavi"));       // Kavi (present)
        System.out.println("floorKey(\"Meena\") : " + map.floorKey("Meena"));     // Mani (greatest key up to Meena)

        // ----------------- ceilingKey(k) -> smallest key GREATER THAN OR EQUAL to k -----------------
        System.out.println("ceilingKey(\"Kavi\") : " + map.ceilingKey("Kavi"));   // Kavi (present)
        System.out.println("ceilingKey(\"Meena\") : " + map.ceilingKey("Meena")); // Priya (smallest key from Meena)

        // ----------------- higherKey(k) -> smallest key STRICTLY GREATER than k -----------------
        System.out.println("higherKey(\"Kavi\") : " + map.higherKey("Kavi"));     // Mani
        System.out.println("higherKey(\"Sita\") : " + map.higherKey("Sita"));     // null (nothing is greater than the last key)

        // ----------------- The same 4 methods that return the whole entry (key and value): lowerEntry, floorEntry, ceilingEntry, higherEntry -----------------
        System.out.println("lowerEntry(\"Kavi\") : " + map.lowerEntry("Kavi"));         // Hari=70
        System.out.println("floorEntry(\"Meena\") : " + map.floorEntry("Meena"));       // Mani=60
        System.out.println("ceilingEntry(\"Meena\") : " + map.ceilingEntry("Meena"));   // Priya=85
        System.out.println("higherEntry(\"Kavi\") : " + map.higherEntry("Kavi"));       // Mani=60

        // ================= SUB MAPS (live VIEWS of the map, not copies) =================
        // ----------------- headMap(to) -> entries whose key is STRICTLY LESS than to. headMap(to, inclusive) -> choose whether to is included -----------------
        System.out.println("headMap(\"Kavi\") : " + map.headMap("Kavi"));              // {Arun=75, Divya=88, Hari=70}
        System.out.println("headMap(\"Kavi\", true) : " + map.headMap("Kavi", true));  // {Arun=75, Divya=88, Hari=70, Kavi=65}

        // ----------------- tailMap(from) -> entries whose key is GREATER THAN OR EQUAL to from. tailMap(from, inclusive) -> choose whether from is included -----------------
        System.out.println("tailMap(\"Kavi\") : " + map.tailMap("Kavi"));              // {Kavi=65, Mani=60, Priya=85, Ram=82, Sita=90}
        System.out.println("tailMap(\"Kavi\", false) : " + map.tailMap("Kavi", false)); // {Mani=60, Priya=85, Ram=82, Sita=90}

        // ----------------- subMap(from, to) -> from is included, to is NOT included. subMap(from, fromInclusive, to, toInclusive) -> choose both -----------------
        System.out.println("subMap(\"Divya\", \"Priya\") : " + map.subMap("Divya", "Priya"));                       // {Divya=88, Hari=70, Kavi=65, Mani=60}
        System.out.println("subMap(\"Divya\", false, \"Priya\", true) : " + map.subMap("Divya", false, "Priya", true));   // {Hari=70, Kavi=65, Mani=60, Priya=85}

        // ----------------- The view is LIVE: a change in the map shows in the view. Adding a key outside the range of the view gives IllegalArgumentException -----------------
        SortedMap<String, Integer> head = map.headMap("Kavi");
        System.out.println("head view : " + head);                          // {Arun=75, Divya=88, Hari=70}
        map.put("Anu", 55);
        System.out.println("head view after map.put(\"Anu\", 55) : " + head);   // {Anu=55, Arun=75, Divya=88, Hari=70}
        try
        {
            head.put("Zed", 1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("Adding a key outside the range of the view gives : " + e);
        }
        map.remove("Anu");

        // ================= REVERSE ORDER =================
        // ----------------- Reverse order view of the map (descendingMap()) -----------------
        System.out.println("descendingMap() : " + map.descendingMap());   // {Sita=90, Ram=82, Priya=85, Mani=60, Kavi=65, Hari=70, Divya=88, Arun=75}

        // ----------------- Reverse order view (reversed()) - Java 21+ same as descendingMap() -----------------
        System.out.println("reversed() : " + map.reversed());

        // ----------------- Keys in ascending order (navigableKeySet()) and in descending order (descendingKeySet()) -----------------
        System.out.println("navigableKeySet() : " + map.navigableKeySet());
        System.out.println("descendingKeySet() : " + map.descendingKeySet());

        // ----------------- Find which comparator is used (comparator()) returns null for natural order -----------------
        System.out.println("Comparator of map (null means natural order) : " + map.comparator());
        System.out.println("Is comparator given for c2 : " + (c2.comparator() != null));

        // ----------------- Get value of a key (get()) returns null if the key is not present -----------------
        System.out.println("get(\"Sita\") : " + map.get("Sita"));   // 90
        System.out.println("get(\"Zed\") : " + map.get("Zed"));     // null

        // ----------------- Get value of a key, or a default value if the key is not present (getOrDefault()) -----------------
        System.out.println("getOrDefault(\"Zed\", 0) : " + map.getOrDefault("Zed", 0));   // 0

        // ----------------- Check whether key is present (containsKey()) O(log n) -----------------
        System.out.println("containsKey(\"Divya\") : " + map.containsKey("Divya"));   // true

        // ----------------- Check whether value is present (containsValue()) slow, O(n), checks all entries -----------------
        System.out.println("containsValue(88) : " + map.containsValue(88));     // true
        System.out.println("containsValue(999) : " + map.containsValue(999));   // false

        // ----------------- Check whether 2 objects are equal (equals()) true if the other object is also a Map with the same entries -----------------
        TreeMap<String, Integer> same = new TreeMap<String, Integer>(map);
        HashMap<String, Integer> hmSame = new HashMap<String, Integer>(map);
        System.out.println("Check equals with another TreeMap (same entries) : " + map.equals(same));       // true
        System.out.println("Check equals with a HashMap (same entries) : " + map.equals(hmSame));           // true
        System.out.println("Check equals with an empty map : " + map.equals(new TreeMap<String, Integer>()));   // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + map.getClass());

        // ----------------- Find hashcode of map (hashCode()) sum of hash codes of all entries, so equal maps have equal hash codes -----------------
        System.out.println("Find hashcode of map : " + map.hashCode());
        System.out.println("Hashcode of HashMap with same entries : " + hmSame.hashCode());

        // ----------------- Find number of entries in map (size()) -----------------
        System.out.println("Find number of entries in map : " + map.size());   // 8

        // ----------------- Check whether map is empty (isEmpty()) -----------------
        System.out.println("Check whether map is empty : " + map.isEmpty());

        // ----------------- Remove the first entry and return it (pollFirstEntry()) / the last entry (pollLastEntry()) return null if the map is empty -----------------
        System.out.println("pollFirstEntry() : " + map.pollFirstEntry());   // Arun=75
        System.out.println("pollLastEntry() : " + map.pollLastEntry());     // Sita=90
        System.out.println("Map after poll methods : " + map);   // {Divya=88, Hari=70, Kavi=65, Mani=60, Priya=85, Ram=82}

        // ================= Map.Entry: change the value while looping (setValue()) =================
        for(Map.Entry<String, Integer> entry : map.entrySet())
        {
            if(entry.getKey().equals("Kavi"))
            {
                System.out.println("setValue(66) returns old value : " + entry.setValue(66));   // 65
            }
        }
        System.out.println("Kavi after setValue() : " + map.get("Kavi"));   // 66

        // ================= VIEWS: keySet(), values(), entrySet() are LIVE views of the map, not copies =================
        // Removing from a view removes the entry from the map. Adding to a view is NOT allowed
        System.out.println("keySet().remove(\"Mani\") : " + map.keySet().remove("Mani"));   // true
        System.out.println("values().remove(70) : " + map.values().remove(70));             // true, removes the first entry that has value 70 (Hari)
        System.out.println("entrySet().removeIf(value < 70) : " + map.entrySet().removeIf(en -> en.getValue() < 70));   // true, removes Kavi=66
        System.out.println("Map after removing through views : " + map);   // {Divya=88, Priya=85, Ram=82}
        try
        {
            map.keySet().add("X");
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("keySet().add() gives : " + e);
        }

        // ----------------- Remove entry by key (remove(key)) returns the removed value, or null if the key is not present -----------------
        System.out.println("remove(\"Priya\") : " + map.remove("Priya"));              // 85
        System.out.println("remove(\"Priya\") again : " + map.remove("Priya"));        // null
        map.put("Kavi", 65);
        map.put("Hari", 70);
        System.out.println("Map before remove(key, value) : " + map);   // {Divya=88, Hari=70, Kavi=65, Ram=82}

        // ----------------- Remove entry only if the key has the given value (remove(key, value)) returns true if removed -----------------
        System.out.println("remove(\"Hari\", 99) : " + map.remove("Hari", 99));   // false, value does not match
        System.out.println("remove(\"Hari\", 70) : " + map.remove("Hari", 70));   // true
        map.put("Sita", 90);
        map.put("Arun", 75);
        System.out.println("Map after remove methods : " + map);   // {Arun=75, Divya=88, Kavi=65, Ram=82, Sita=90}

        // ----------------- Replace value of an existing key (replace(key, value)) returns the old value, or null if the key is not present (nothing is added) -----------------
        System.out.println("replace(\"Arun\", 78) returns old value : " + map.replace("Arun", 78));   // 75
        System.out.println("replace(\"Zed\", 1) returns : " + map.replace("Zed", 1));                  // null, Zed is NOT added

        // ----------------- Replace value only if the key has the given old value (replace(key, oldValue, newValue)) returns true if replaced -----------------
        System.out.println("replace(\"Arun\", 78, 80) : " + map.replace("Arun", 78, 80));   // true
        System.out.println("replace(\"Arun\", 1, 2) : " + map.replace("Arun", 1, 2));       // false

        // ----------------- Replace all values using a function (replaceAll()) here every value gets 5 more -----------------
        map.replaceAll((k, v) -> v + 5);
        System.out.println("After replaceAll() : " + map);   // {Arun=85, Divya=93, Kavi=70, Ram=87, Sita=95}

        // ----------------- computeIfAbsent(key, function) -> if the key is absent, calculates the value and adds it. Returns the value -----------------
        System.out.println("computeIfAbsent(\"Mani\", ...) : " + map.computeIfAbsent("Mani", k -> 60));   // 60, added
        System.out.println("computeIfAbsent(\"Ram\", ...) : " + map.computeIfAbsent("Ram", k -> 1));     // 87, key is present, not changed

        // ----------------- computeIfPresent(key, function) -> if the key is present, calculates the new value. Returns the new value, or null if the key is absent -----------------
        System.out.println("computeIfPresent(\"Ram\", ...) : " + map.computeIfPresent("Ram", (k, v) -> v + 10));   // 97
        System.out.println("computeIfPresent(\"Zed\", ...) : " + map.computeIfPresent("Zed", (k, v) -> v + 10));   // null, nothing happens

        // ----------------- compute(key, function) -> calculates the new value for the key whether it is present or not. If the function returns null, the entry is REMOVED -----------------
        System.out.println("compute(\"Sita\", ...) : " + map.compute("Sita", (k, v) -> (v == null) ? 1 : v + 1));   // 96
        System.out.println("compute(\"Neha\", ...) : " + map.compute("Neha", (k, v) -> (v == null) ? 1 : v + 1));   // 1, Neha is added
        System.out.println("compute(\"Neha\", return null) : " + map.compute("Neha", (k, v) -> null));              // null, Neha is removed

        // ----------------- merge(key, value, function) -> if the key is absent, adds the value. If present, the function combines the old and the new value. If the function returns null, the entry is REMOVED -----------------
        System.out.println("merge(\"Ram\", 3, sum) : " + map.merge("Ram", 3, Integer::sum));       // 100
        System.out.println("merge(\"Hema\", 50, sum) : " + map.merge("Hema", 50, Integer::sum));   // 50, Hema is added
        System.out.println("merge(\"Hema\", 5, sum) : " + map.merge("Hema", 5, Integer::sum));     // 55
        System.out.println("merge(\"Hema\", 0, return null) : " + map.merge("Hema", 0, (oldV, newV) -> null));   // null, Hema is removed
        System.out.println("Map after compute and merge methods : " + map);   // {Arun=85, Divya=93, Kavi=70, Mani=60, Ram=100, Sita=96}

        // ----------------- Display all entries using forEach method (BiConsumer: key and value) in sorted order of keys -----------------
        System.out.println("Display entries using forEach method : ");
        map.forEach((k, v) -> System.out.println(k + " -> " + v));

        // ----------------- Remove entry while looping using iterator remove() (safe way) -----------------
        Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        while(it.hasNext())
        {
            if(it.next().getKey().equals("Mani"))
            {
                it.remove();
            }
        }
        System.out.println("Map after removing Mani using iterator remove() : " + map);   // {Arun=85, Divya=93, Kavi=70, Ram=100, Sita=96}

        // ----------------- Use stream on entrySet() -----------------
        System.out.println("Entries with marks above 90 using stream() : ");
        map.entrySet().stream().filter(en -> en.getValue() > 90).forEach(System.out::println);   // Divya=93, Ram=100, Sita=96

        System.out.println("Entries sorted by value using stream() : ");
        map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue()).forEach(System.out::println);   // Kavi=70, Arun=85, Divya=93, Sita=96, Ram=100

        System.out.println("Name with the highest marks : " + Collections.max(map.entrySet(), Map.Entry.<String, Integer>comparingByValue()).getKey());   // Ram
        System.out.println("Sum of all marks : " + map.values().stream().mapToInt(Integer::intValue).sum());   // 444

        // ----------------- Copy map using constructor (keeps the order, and the comparator if the source is a SortedMap) -----------------
        TreeMap<String, Integer> copy = new TreeMap<String, Integer>(map);
        System.out.println("Copy of map by constructor : " + copy);

        // ----------------- Copy map using clone() (needs a cast, shallow copy, keeps the comparator) -----------------
        TreeMap<String, Integer> cl = (TreeMap<String, Integer>)map.clone();
        System.out.println("Copy of TreeMap using clone() : " + cl);

        // ----------------- Keep only some keys using keySet().retainAll() -----------------
        System.out.println("keySet().retainAll() returns : " + copy.keySet().retainAll(Arrays.asList("Ram", "Sita")));   // true
        System.out.println("Copy after keySet().retainAll() : " + copy);   // {Ram=100, Sita=96}

        // ================= GRADE LOOKUP using floorEntry() (key = lowest mark of the grade, value = grade) =================
        TreeMap<Integer, String> grades = new TreeMap<Integer, String>();
        grades.put(0, "F");
        grades.put(50, "D");
        grades.put(60, "C");
        grades.put(70, "B");
        grades.put(80, "A");
        grades.put(90, "S");
        for(int score : new int[] {95, 85, 72, 60, 49})
        {
            System.out.println("Score " + score + " -> grade " + grades.floorEntry(score).getValue());   // S, A, B, C, F
        }

        // ================= SortedMap and NavigableMap REFERENCES =================
        SortedMap<String, Integer> sm = new TreeMap<String, Integer>(src);
        System.out.println("SortedMap reference : " + sm + ", firstKey : " + sm.firstKey() + ", lastKey : " + sm.lastKey() + ", headMap(\"Ram\") : " + sm.headMap("Ram"));
        NavigableMap<String, Integer> nm = new TreeMap<String, Integer>(src);
        System.out.println("NavigableMap reference : floorKey(\"Ram\") : " + nm.floorKey("Ram") + ", higherKey(\"Ram\") : " + nm.higherKey("Ram") + ", descendingMap() : " + nm.descendingMap());

        // ================= OWN ORDER OF KEYS USING COMPARATOR =================
        // Natural order: capital letters come before small letters
        TreeMap<String, Integer> natural = new TreeMap<String, Integer>();
        natural.put("ram", 1);
        natural.put("Ram", 2);
        natural.put("SITA", 3);
        natural.put("arun", 4);
        System.out.println("Natural order : " + natural);   // {Ram=2, SITA=3, arun=4, ram=1}

        // Case insensitive order: "ram" and "Ram" compare as equal, so the second put() only REPLACES the value, and the old key "ram" stays
        TreeMap<String, Integer> ci = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        ci.put("ram", 1);
        System.out.println("put(\"Ram\", 2) returns old value (same key as ram, ignoring case) : " + ci.put("Ram", 2));   // 1
        ci.put("SITA", 3);
        ci.put("arun", 4);
        System.out.println("Case insensitive order : " + ci);   // {arun=4, ram=2, SITA=3}

        // Shortest key first: keys of the same length are treated as the SAME KEY (compare returns 0)
        Comparator<String> byLength = Comparator.comparing(String::length);
        TreeMap<String, Integer> byLen = new TreeMap<String, Integer>(byLength);
        byLen.put("Ram", 1);
        byLen.put("Sita", 2);
        byLen.put("Arun", 3);
        byLen.put("Divya", 4);
        System.out.println("By length only (Arun replaced the value of Sita, key Sita stays) : " + byLen);   // {Ram=1, Sita=3, Divya=4}

        // Fix: compare by length first and then by key
        Comparator<String> byLengthThenName = byLength.thenComparing(Comparator.naturalOrder());
        TreeMap<String, Integer> byLen2 = new TreeMap<String, Integer>(byLengthThenName);
        byLen2.put("Ram", 1);
        byLen2.put("Sita", 2);
        byLen2.put("Arun", 3);
        byLen2.put("Divya", 4);
        System.out.println("By length then name : " + byLen2);   // {Ram=1, Arun=3, Sita=2, Divya=4}

        // ================= CUSTOM CLASS AS KEY: compareTo() decides which keys are the same =================
        TreeMap<Student1, String> tm1 = new TreeMap<Student1, String>();
        tm1.put(new Student1("Ram", 80), "A");
        tm1.put(new Student1("Sita", 90), "B");
        tm1.put(new Student1("Arun", 80), "C");
        System.out.println("compareTo() with marks only, size (Arun is the same key as Ram) : " + tm1.size());   // 2
        System.out.println("First key : " + tm1.firstKey().name + ", its value : " + tm1.firstEntry().getValue());   // Ram, C (the old key stays, the value is replaced)

        TreeMap<Student2, String> tm2 = new TreeMap<Student2, String>();
        tm2.put(new Student2("Ram", 80), "A");
        tm2.put(new Student2("Sita", 90), "B");
        tm2.put(new Student2("Arun", 80), "C");
        System.out.println("compareTo() with marks then name, size : " + tm2.size());   // 3
        System.out.println("First key : " + tm2.firstKey().name);                       // Arun (marks 80, name before Ram)

        // ================= WORD COUNT using merge() gives the result sorted by word =================
        String[] words = {"b", "a", "b", "c", "a", "b"};
        TreeMap<String, Integer> count = new TreeMap<String, Integer>();
        for(String word : words)
        {
            count.merge(word, 1, Integer::sum);
        }
        System.out.println("Word count (sorted by word) : " + count);   // {a=2, b=3, c=1}

        // ================= GROUPING using computeIfAbsent() (key = length of name, value = list of names) =================
        TreeMap<Integer, List<String>> byNameLength = new TreeMap<Integer, List<String>>();
        for(String name : Arrays.asList("Divya", "Ram", "Sita", "Arun"))
        {
            byNameLength.computeIfAbsent(name.length(), k -> new ArrayList<String>()).add(name);
        }
        System.out.println("Names grouped by length (sorted by length) : " + byNameLength);   // {3=[Ram], 4=[Sita, Arun], 5=[Divya]}

        // ================= NULL KEY is NOT allowed with natural order (NullPointerException). NULL VALUES are allowed =================
        TreeMap<String, Integer> nullMap = new TreeMap<String, Integer>();
        try
        {
            nullMap.put(null, 1);
        }
        catch(NullPointerException e)
        {
            System.out.println("put(null, 1) with natural order gives NullPointerException");
        }
        nullMap.put("C", null);
        System.out.println("get(\"C\") (value is null) : " + nullMap.get("C"));         // null
        System.out.println("containsKey(\"C\") : " + nullMap.containsKey("C"));         // true

        // null key is possible only with a Comparator that handles null
        Comparator<String> nullSafe = Comparator.nullsFirst(Comparator.<String>naturalOrder());
        TreeMap<String, Integer> nullAllowed = new TreeMap<String, Integer>(nullSafe);
        nullAllowed.put("B", 2);
        nullAllowed.put(null, 1);
        nullAllowed.put("A", 3);
        System.out.println("TreeMap with nullsFirst comparator : " + nullAllowed + ", get(null) : " + nullAllowed.get(null));   // {null=1, A=3, B=2}, 1

        // ================= KEYS MUST BE COMPARABLE and of the SAME TYPE (ClassCastException) =================
        TreeMap<Object, String> notComparable = new TreeMap<Object, String>();
        try
        {
            notComparable.put(new Object(), "x");
        }
        catch(ClassCastException e)
        {
            System.out.println("put(new Object(), ...) gives ClassCastException (Object is not Comparable)");
        }

        TreeMap<Object, String> mixed = new TreeMap<Object, String>();
        mixed.put(10, "a");
        try
        {
            mixed.put("Ram", "b");
        }
        catch(ClassCastException e)
        {
            System.out.println("Adding a String key to a map of Integer keys gives ClassCastException");
        }

        // ================= EMPTY MAP =================
        TreeMap<String, Integer> empty = new TreeMap<String, Integer>();
        System.out.println("firstEntry() on empty map : " + empty.firstEntry());           // null
        System.out.println("pollFirstEntry() on empty map : " + empty.pollFirstEntry());   // null
        System.out.println("floorKey(\"A\") on empty map : " + empty.floorKey("A"));        // null
        try
        {
            empty.firstKey();
        }
        catch(NoSuchElementException e)
        {
            System.out.println("firstKey() on empty map gives : " + e);
        }

        // ================= FAIL-FAST ITERATOR: adding a new key while looping gives ConcurrentModificationException =================
        TreeMap<String, Integer> ff = new TreeMap<String, Integer>();
        ff.put("A", 1);
        ff.put("B", 2);
        ff.put("C", 3);
        try
        {
            for(String item : ff.keySet())
            {
                ff.put(item, 4);
                ff.put("D", 4);
            }
        }
        catch(ConcurrentModificationException e)
        {
            System.out.println("Changing map while looping gives : " + e);
        }

        // ================= NO INDEX METHODS =================
        // map.get(0) looks for the KEY 0, it is not an index. map.indexOf(), map.sort(), map.subList() -> compile error, Map is not a List
        // map.add("x"), map.contains("x") -> compile error, Map is not a Collection. Use put() and containsKey()

        // ----------------- Clear all entries in map (clear()) -----------------
        map.clear();
        System.out.println("Clear all entries in map : " + map);
    }
}