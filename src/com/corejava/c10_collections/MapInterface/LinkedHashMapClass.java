/*
LINKEDHASHMAP:-
-> LinkedHashMap stores KEY - VALUE pairs and keeps the ORDER. Keys are UNIQUE. Values can repeat
   By default the order is the INSERTION ORDER. It can also be the ACCESS ORDER (the most recently used entry goes to the end)
   Real life example: a guest register with the room number. Each guest is written once, in the order of arrival
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as pairs within curly brackets {Ram=80, Sita=90}. The pairs come in the order
-> Class hierarchy: LinkedHashMap extends HashMap. HashMap extends AbstractMap and implements Map
   From Java 21 LinkedHashMap also implements SequencedMap. SequencedMap extends Map
   Also implements Cloneable and Serializable. Map does NOT extend Collection or Iterable
-> It is available since Java 1.4 (package java.util)
-> LinkedHashMap is NOT a Collection, List or Set. So it has no add(), contains(), get(index)
-> We can create the object with Map, HashMap, SequencedMap (Java 21+) or LinkedHashMap reference
   ex: Map<String, Integer> map = new LinkedHashMap<>();                 -> Map methods
   ex: HashMap<String, Integer> map = new LinkedHashMap<>();             -> Map + HashMap methods + clone()
   ex: SequencedMap<String, Integer> map = new LinkedHashMap<>();        -> Map + putFirst, putLast, firstEntry, lastEntry, pollFirstEntry, pollLastEntry, reversed (Java 21+)
   ex: LinkedHashMap<String, Integer> map = new LinkedHashMap<>();       -> all methods
-> The reference decides which methods we can use. With Map or HashMap reference the Java 21 sequenced methods are hidden
-> Mention the datatype of key and value while creating the object (generics), otherwise they are treated as Object type
   ex: LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
-> Must import java.util.LinkedHashMap and java.util.Map (and other classes/interfaces we use)
-> LinkedHashMap has 5 constructors (and 1 static method):
   LinkedHashMap()                                                -> initial capacity 16, load factor 0.75, insertion order
   LinkedHashMap(int initialCapacity)                             -> given initial capacity, insertion order
   LinkedHashMap(int initialCapacity, float loadFactor)           -> given initial capacity and load factor, insertion order
   LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder) -> accessOrder true = ACCESS ORDER, false = insertion order
   LinkedHashMap(Map m)                                           -> copy all entries of another map in its order
   LinkedHashMap.newLinkedHashMap(int numMappings)                -> (Java 19+) a map that can hold the given number of entries without resizing
   Capacity must not be negative and load factor must be more than 0, else IllegalArgumentException
-> Methods of HashMap and Map that also work here:
   Add / change : put(), putAll(), putIfAbsent(), replace(key, value), replace(key, oldValue, newValue), replaceAll()
   Read         : get(), getOrDefault(), containsKey(), containsValue(), size(), isEmpty()
   Remove       : remove(key), remove(key, value), clear()
   Views        : keySet(), values(), entrySet() (in order)
   Functions    : computeIfAbsent(), computeIfPresent(), compute(), merge(), forEach()
   Other        : equals(), hashCode(), toString(), clone()
-> Sequenced methods (Java 21+, only with LinkedHashMap or SequencedMap reference):
   putFirst(k, v)        -> puts the entry at the START. Returns the old value or null
   putLast(k, v)         -> puts the entry at the END. Returns the old value or null
   firstEntry()          -> returns the first entry, or null if the map is empty
   lastEntry()           -> returns the last entry, or null if the map is empty
   pollFirstEntry()      -> removes and returns the first entry, or null if the map is empty
   pollLastEntry()       -> removes and returns the last entry, or null if the map is empty
   reversed()            -> reverse order VIEW of the map (not a copy). Changes in the view change the map
   sequencedKeySet(), sequencedValues(), sequencedEntrySet() -> ordered views of keys, values and entries (they have getFirst(), getLast(), reversed())
   firstEntry(), lastEntry(), pollFirstEntry() and pollLastEntry() give unmodifiable COPIES of the entry. setValue() on them is not supported
   putFirst() and putLast() of an EXISTING key move that entry to the start or the end and replace its value
-> Method for our own class: removeEldestEntry(Map.Entry eldest)
   It is a protected method. put(), putAll(), putIfAbsent(), computeIfAbsent(), compute() and merge() call it after adding a new entry
   If it returns true, the eldest (first) entry is removed. The default returns false
   We extend LinkedHashMap and override it. Used to make a LRU cache or a fixed size map
-> Methods NOT available in LinkedHashMap:
   add(), contains(), get(index), indexOf(), sort(), subList(), iterator()     (not a Collection or List. Use keySet(), values() or entrySet() for looping)
   firstKey(), lastKey(), floorKey(), ceilingKey(), headMap(), tailMap(), subMap(), descendingMap()   (only in TreeMap. In LinkedHashMap use firstEntry().getKey())
-> We can directly print the object: System.out.println(map);
-> Keys are unique. put() with an existing key does NOT add a new entry. It REPLACES the value and returns the old value
-> It allows ONE null key and many null values
-> It FOLLOWS the order (HashMap does not)
-> In INSERTION ORDER mode, put() of an existing key does NOT change its position. Only putFirst() and putLast() move it
-> In ACCESS ORDER mode, every access moves the entry to the END (see below)
-> It is NOT thread-safe
-> How the same key is found: first by hashCode() and then by equals() (same as HashMap)
   For our own class as a key we must override BOTH equals() and hashCode()
-> equals(): true if the other object is also a Map with the same entries. ORDER DOES NOT MATTER
-> hashCode(): sum of the hash codes of all entries

ACCESS ORDER (accessOrder = true):-
-> Every ACCESS moves the entry to the END of the order. So the FIRST entry is the least recently used and the LAST entry is the most recently used
-> These methods count as an access:
   get(), getOrDefault(), put() of an existing key, putIfAbsent() of an existing key, replace() when the value is replaced,
   compute(), computeIfAbsent(), computeIfPresent(), merge(), putAll() (one access for each entry)
-> These do NOT count as an access: containsKey(), containsValue(), size(), keySet(), values(), entrySet(), iteration, remove()
-> In access order mode, get() is a STRUCTURAL change. So calling get() while looping over the map gives ConcurrentModificationException
   EX: new LinkedHashMap<>(16, 0.75f, true) with A=1, B=2, C=3
   get("A")        -> {B=2, C=3, A=1}
   get("B")        -> {C=3, A=1, B=2}
   put("C", 30)    -> {A=1, B=2, C=30}

LRU CACHE (Least Recently Used):-
-> A cache that keeps only the last N used entries. When it is full, the least recently used entry is removed
-> Use access order + removeEldestEntry()
   class LRUCache<K, V> extends LinkedHashMap<K, V>
   {
       private final int capacity;
       LRUCache(int capacity) { super(16, 0.75f, true); this.capacity = capacity; }
       protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
   }
   EX: capacity 3. put A, B, C -> {A=1, B=2, C=3}.  get("A") -> {B=2, C=3, A=1}.  put("D", 4) -> D is added, size is 4 which is more than 3, so the eldest B is removed -> {C=3, A=1, D=4}
-> With INSERTION order + removeEldestEntry() we get a FIFO cache (the oldest inserted entry is removed first)
-> This cache is NOT thread-safe. For many threads wrap it: Collections.synchronizedMap(new LRUCache<>(100))

INTERNAL STORAGE:-
-> LinkedHashMap works exactly like HashMap (array of buckets, hash, index, collision chain, resize, tree) AND ALSO keeps a DOUBLY LINKED LIST through all entries
   So there are 2 structures working together:
   1. Hash table (array of buckets)  -> for fast put, get, remove, containsKey
   2. Doubly linked list             -> for the ORDER
-> LinkedHashSet is built on LinkedHashMap. In a LinkedHashSet only the keys are stored
-> Each entry has: hash, key, value, next (next entry in the same bucket), before and after (previous and next entry in the order)
   Entry: [ hash | key | value | next | before | after ]
-> It keeps head (first entry) and tail (last entry) of the linked list
-> EXAMPLE (the same 9 entries and real bucket numbers as in the HashMap notes, table size 16). put order:
   Ram=80, Sita=90, Arun=75, Divya=88, Kavi=65, Hari=70, Vijay=72, Priya=85, Kumar=60

   Part 1: the hash table (the same as in HashMap, the index decides the bucket)
   index   bucket
     2     [Hari=70] -> [Vijay=72] -> null        <- collision, same bucket, linked by "next"
     3     [Priya=85] -> [Kumar=60] -> null       <- collision
     4     [Sita=90] -> null
     5     [Arun=75] -> null
     6     [Divya=88] -> null
    10     [Kavi=65] -> null
    15     [Ram=80] -> null
    (all other buckets are empty)

   Part 2: the linked list (the order, linked by "before" and "after")
   head -> [Ram=80] <-> [Sita=90] <-> [Arun=75] <-> [Divya=88] <-> [Kavi=65] <-> [Hari=70] <-> [Vijay=72] <-> [Priya=85] <-> [Kumar=60] <- tail

   The same entry objects are in both parts. The hash table finds an entry fast. The linked list gives the order

   System.out.println(map) walks the LINKED LIST from head to tail:
   LinkedHashMap -> {Ram=80, Sita=90, Arun=75, Divya=88, Kavi=65, Hari=70, Vijay=72, Priya=85, Kumar=60}
   HashMap walks the TABLE from index 0 to 15:
   HashMap       -> {Hari=70, Vijay=72, Priya=85, Kumar=60, Sita=90, Arun=75, Divya=88, Kavi=65, Ram=80}
-> put(key, value) with a NEW key: same steps as HashMap (hash, index, bucket), and the new entry is also linked at the END of the linked list (tail)
   After the put, removeEldestEntry() is called with the first entry. If it returns true, the first entry is removed
-> put(key, value) with an EXISTING key: only the value is replaced. In insertion order mode the position does not change
   In access order mode the entry is also moved to the end
-> get(key): find the entry through the hash table. In access order mode the entry is moved to the end of the linked list:
   it is unlinked from its place (its before and after entries are joined) and linked after the tail. Its bucket in the table does not change
   EX: head -> [A] <-> [B] <-> [C] <- tail.   get("A") ->   head -> [B] <-> [C] <-> [A] <- tail
-> remove(key): the entry is removed from its bucket chain and also unlinked from the linked list
-> putFirst() / putLast() (Java 21+): the entry is linked at the head / tail. If the key already existed, its entry is moved there
-> firstEntry() / lastEntry() / pollFirstEntry() / pollLast(): read or unlink the head / tail of the linked list. O(1)
-> RESIZE (13th entry, table 16 -> 32): only the hash table is rebuilt. The linked list is NOT changed, so the ORDER STAYS THE SAME
   (In a HashMap the print order changes after a resize. In a LinkedHashMap it does not)
-> Default capacity is 16 and load factor 0.75. A chain of 8 or more entries becomes a tree when the table size is 64 or more (same as HashMap)
-> null key: its hash is 0, so it goes to bucket 0. The linked list keeps its position in the order
-> Iteration and containsValue() walk the linked list, so the time is O(number of entries), not O(table size + entries) as in HashMap
   A big initial capacity does not make looping slow in LinkedHashMap
-> reversed(): a view that goes from tail to head. It does not copy the entries
-> clone() makes a SHALLOW copy: a new map with the same order, but the same key and value objects
-> More memory than HashMap, because each entry has 2 extra references (before and after)
-> Mutable keys: if a field used in hashCode() is changed after using the object as a key, get() cannot find it. Use immutable keys

OPERATIONS (time):-
-> put(), get(), remove(), containsKey(), getOrDefault(), putIfAbsent(), compute methods, merge() -> O(1) on average (O(log n) in the worst case)
-> putFirst(), putLast(), firstEntry(), lastEntry(), pollFirstEntry(), pollLastEntry()           -> O(1)
-> reversed()                                       -> O(1) (it is only a view)
-> containsValue()                                  -> O(n)
-> size(), isEmpty()                                -> O(1)
-> looping, forEach(), toString()                   -> O(n)
-> clear()                                          -> O(table size)

ITERATION:-
-> LinkedHashMap is not Iterable. We cannot use for-each on the map itself. Use one of these (all in the ORDER):
   for(String key : map.keySet())                          -> only keys
   for(Integer value : map.values())                       -> only values
   for(Map.Entry<String, Integer> en : map.entrySet())     -> key and value together (best way)
   map.forEach((k, v) -> ...)                              -> key and value with a lambda
-> For the reverse order use map.reversed() (Java 21+), for example map.reversed().forEach(...)
-> The iterator is FAIL-FAST. Adding or removing entries while looping (not through the iterator) gives ConcurrentModificationException
   In ACCESS ORDER mode, get() is also a change, so it gives the exception too
-> To remove while looping, use iterator().remove(), entrySet().removeIf(), keySet().removeIf() or values().removeIf()

REAL TIME USES:-
-> LRU cache (access order + removeEldestEntry)
-> Keep key-value data in the order it was added: ordered settings, ordered JSON like data, form fields in order
-> Word count or frequency count where the result must be in the order of first appearance: map.merge(word, 1, Integer::sum)
-> Grouping data and keeping the group order: map.computeIfAbsent(key, k -> new ArrayList<>()).add(item)
-> Recently used items, recent searches, recent files (access order)
-> Remove duplicate keys from data and keep the first appearance order
-> Copy a HashMap and keep a predictable order for printing and testing

ADVANTAGE:-
-> Unique keys and the order is kept (insertion order or access order)
-> get(), put() and remove() are fast, O(1) on average, the same as HashMap
-> Looping is predictable and faster than HashMap when the capacity is big (O(n))
-> Easy LRU cache with removeEldestEntry()
-> Allows one null key and many null values
-> From Java 21 we can work at both ends: putFirst(), putLast(), firstEntry(), lastEntry(), pollFirstEntry(), pollLastEntry(), reversed()
-> The order does not change when the map is resized

DISADVANTAGE:-
-> More memory than HashMap (2 extra references for every entry)
-> Slightly slower than HashMap for put and remove (the linked list must also be updated)
-> No access by index
-> Not sorted. It keeps the insertion (or access) order, not the sorted order of the keys
-> Needs correct equals() and hashCode() in our own key classes
-> Changing a mutable key after using it breaks get()
-> In access order mode, get() changes the map, so it is not safe inside a loop or for many threads without a lock
-> Not thread-safe
-> Iterator is fail-fast
-> get() gives null for both "key absent" and "value is null"

NOTE:-
-> Use LinkedHashMap when we need fast lookup by key AND the order. Use HashMap when the order is not needed (less memory, slightly faster). Use TreeMap for sorted keys
-> For a thread-safe version use Collections.synchronizedMap(new LinkedHashMap<>()). ConcurrentHashMap does not keep the order
-> For an LRU cache, always create the map with accessOrder true. Otherwise it is only a FIFO cache
-> To use putFirst(), firstEntry(), reversed() etc. we need Java 21+ and the LinkedHashMap or SequencedMap reference
-> In Java 20 and below there is no firstEntry() or lastEntry() in LinkedHashMap. Use map.entrySet().iterator().next() for the first entry
-> Use entrySet() for looping when both key and value are needed. Do not call get() inside a keySet() loop (in access order mode it also changes the order)
-> Use putIfAbsent(), computeIfAbsent() and merge() instead of "if (!map.containsKey(k)) map.put(k, v)"
-> Use containsKey() to check whether a key is present. Do not use get() != null when null values are possible
-> Methods that are available in Object class, Map interface and HashMap class all work in LinkedHashMap class
*/

package com.corejava.c10_collections.MapInterface;
import java.util.LinkedHashMap;
import java.util.SequencedMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.ConcurrentModificationException;

public class LinkedHashMapClass
{
    // Key class WITHOUT equals() and hashCode() -> LinkedHashMap cannot find the same key again (uses object address)
    static class Student1
    {
        String name;

        Student1(String name)
        {
            this.name = name;
        }
    }

    // Key class WITH equals() and hashCode() -> LinkedHashMap finds the same key by name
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

    // LRU cache (Least Recently Used): access order + removeEldestEntry()
    static class LRUCache<K, V> extends LinkedHashMap<K, V>
    {
        private final int capacity;

        LRUCache(int capacity)
        {
            super(16, 0.75f, true);   // true = access order
            this.capacity = capacity;
        }

        // Called by put() after a new entry is added. If it returns true, the eldest (first) entry is removed
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest)
        {
            return size() > capacity;
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        // ----------------- LinkedHashMap constructors (5) + 1 static method -----------------
        // LinkedHashMap extends HashMap. It stores KEY - VALUE pairs in a hash table AND a doubly linked list that keeps the ORDER
        // Default order is INSERTION ORDER, so the output order below is always the same
        // Use LinkedHashMap reference to get everything (Map, HashMap, clone(), removeEldestEntry() and the Java 21 sequenced methods)
        // With Map or HashMap reference the Java 21 sequenced methods (putFirst, firstEntry, reversed etc.) are hidden. With SequencedMap reference (Java 21+) they are available

        // 1) LinkedHashMap() -> initial capacity 16, load factor 0.75, insertion order
        LinkedHashMap<String, Integer> m1 = new LinkedHashMap<String, Integer>();
        System.out.println("LinkedHashMap() -> size : " + m1.size());

        // 2) LinkedHashMap(int initialCapacity) -> given initial capacity
        LinkedHashMap<String, Integer> m2 = new LinkedHashMap<String, Integer>(20);
        System.out.println("LinkedHashMap(20) -> size : " + m2.size());

        // 3) LinkedHashMap(int initialCapacity, float loadFactor) -> table grows when entries > capacity * loadFactor
        LinkedHashMap<String, Integer> m3 = new LinkedHashMap<String, Integer>(16, 0.5f);
        for(int i = 1; i <= 6; i++)
        {
            m3.put("N" + i, i);
        }
        System.out.println("LinkedHashMap(16, 0.5f) after adding 6 entries : " + m3);   // {N1=1, N2=2, N3=3, N4=4, N5=5, N6=6}

        // 4) LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder) -> accessOrder true means ACCESS ORDER (see the demo below)
        LinkedHashMap<String, Integer> m4 = new LinkedHashMap<String, Integer>(16, 0.75f, true);
        System.out.println("LinkedHashMap(16, 0.75f, true) -> size : " + m4.size());

        // 5) LinkedHashMap(Map m) -> copy all entries of another map in its order
        LinkedHashMap<String, Integer> src = new LinkedHashMap<String, Integer>();
        src.put("Ram", 80);
        src.put("Sita", 90);
        LinkedHashMap<String, Integer> m5 = new LinkedHashMap<String, Integer>(src);
        System.out.println("LinkedHashMap(Map) : " + m5);   // {Ram=80, Sita=90}

        // 6) LinkedHashMap.newLinkedHashMap(int numMappings) -> Java 19+, a map that can hold the given number of entries without resizing
        LinkedHashMap<String, Integer> m6 = LinkedHashMap.newLinkedHashMap(10);
        System.out.println("LinkedHashMap.newLinkedHashMap(10) -> size : " + m6.size());

        try
        {
            new LinkedHashMap<String, Integer>(-1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("LinkedHashMap(-1) gives : " + e);
        }

        // ----------------- Main map for operations (key = name, value = marks) -----------------
        LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();

        // ----------------- Add entry at the end (put()) returns the OLD value of the key, or null if the key is new -----------------
        System.out.println("put(\"Ram\", 80) returns : " + map.put("Ram", 80));   // null
        map.put("Sita", 90);
        map.put("Arun", 75);
        map.put("Divya", 88);
        map.put("Kavi", 65);
        System.out.println("Map entries (insertion order) : " + map);   // {Ram=80, Sita=90, Arun=75, Divya=88, Kavi=65}

        // ----------------- put() with an existing key REPLACES the value and returns the old value. The POSITION does not change in insertion order mode -----------------
        System.out.println("put(\"Ram\", 82) returns old value : " + map.put("Ram", 82));   // 80
        System.out.println("Map after put() of existing key (Ram stays first) : " + map);   // {Ram=82, Sita=90, Arun=75, Divya=88, Kavi=65}

        // ----------------- Add all entries of another map (putAll()) in the order of that map -----------------
        LinkedHashMap<String, Integer> extra = new LinkedHashMap<String, Integer>();
        extra.put("Priya", 85);
        extra.put("Hari", 70);
        map.putAll(extra);
        System.out.println("After putAll() : " + map);   // {Ram=82, Sita=90, Arun=75, Divya=88, Kavi=65, Priya=85, Hari=70}

        // ----------------- Add entry only if the key is absent (putIfAbsent()) returns the existing value, or null if it added the entry -----------------
        System.out.println("putIfAbsent(\"Ram\", 50) returns : " + map.putIfAbsent("Ram", 50));     // 82, not changed
        System.out.println("putIfAbsent(\"Mani\", 60) returns : " + map.putIfAbsent("Mani", 60));   // null, Mani is added at the end
        System.out.println("After putIfAbsent() : " + map);   // {Ram=82, Sita=90, Arun=75, Divya=88, Kavi=65, Priya=85, Hari=70, Mani=60}

        // ================= SEQUENCED METHODS (Java 21+, only with LinkedHashMap or SequencedMap reference) =================
        // ----------------- Add entry at the START (putFirst()) / at the END (putLast()) returns the old value or null -----------------
        System.out.println("putFirst(\"Anu\", 55) returns : " + map.putFirst("Anu", 55));       // null
        System.out.println("putLast(\"Vijay\", 72) returns : " + map.putLast("Vijay", 72));     // null
        System.out.println("After putFirst() and putLast() : " + map);   // {Anu=55, Ram=82, ..., Mani=60, Vijay=72}

        // ----------------- putFirst() / putLast() of an existing key MOVES it (and replaces the value). put() does not move it -----------------
        System.out.println("putLast(\"Ram\", 83) returns old value : " + map.putLast("Ram", 83));    // 82, Ram moves to the end
        System.out.println("Ram moved to the end : " + map);
        System.out.println("putFirst(\"Ram\", 82) returns old value : " + map.putFirst("Ram", 82));  // 83, Ram moves to the start
        System.out.println("Ram moved to the start : " + map);   // {Ram=82, Anu=55, Sita=90, Arun=75, Divya=88, Kavi=65, Priya=85, Hari=70, Mani=60, Vijay=72}

        // ----------------- Get the first entry (firstEntry()) and the last entry (lastEntry()) return null if the map is empty. They are snapshots (copies) -----------------
        System.out.println("firstEntry() : " + map.firstEntry());   // Ram=82
        System.out.println("lastEntry() : " + map.lastEntry());     // Vijay=72
        try
        {
            map.firstEntry().setValue(1);
            System.out.println("setValue() on firstEntry() worked, but it changes only the copy");
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("setValue() on firstEntry() gives : " + e);
        }

        // ----------------- Ordered views (sequencedKeySet(), sequencedValues(), sequencedEntrySet()) -----------------
        System.out.println("sequencedKeySet() : " + map.sequencedKeySet());
        System.out.println("sequencedValues() : " + map.sequencedValues());
        System.out.println("sequencedEntrySet().getFirst() : " + map.sequencedEntrySet().getFirst());

        // ----------------- Reverse order view of the map (reversed()) it is a VIEW, not a copy -----------------
        System.out.println("reversed() : " + map.reversed());
        System.out.println("reversed().firstEntry() : " + map.reversed().firstEntry());   // Vijay=72

        // ----------------- Display map entries using enhanced for loop on entrySet() in insertion order -----------------
        System.out.println("Map entries display one by one using entrySet() : ");
        for(Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // ----------------- Display only keys (keySet()) and only values (values()) in order -----------------
        System.out.println("keySet() : " + map.keySet());
        System.out.println("values() : " + map.values());
        System.out.println("entrySet() : " + map.entrySet());

        // ----------------- Get value of a key (get()) returns null if the key is not present -----------------
        System.out.println("get(\"Sita\") : " + map.get("Sita"));   // 90
        System.out.println("get(\"Zed\") : " + map.get("Zed"));     // null

        // ----------------- Get value of a key, or a default value if the key is not present (getOrDefault()) -----------------
        System.out.println("getOrDefault(\"Zed\", 0) : " + map.getOrDefault("Zed", 0));   // 0

        // ----------------- Check whether key is present (containsKey()) fast, O(1) on average -----------------
        System.out.println("containsKey(\"Divya\") : " + map.containsKey("Divya"));   // true

        // ----------------- Check whether value is present (containsValue()) O(n), goes through the linked list -----------------
        System.out.println("containsValue(88) : " + map.containsValue(88));     // true
        System.out.println("containsValue(999) : " + map.containsValue(999));   // false

        // ----------------- Check whether 2 objects are equal (equals()) true if the other object is also a Map with the same entries, ORDER DOES NOT MATTER -----------------
        LinkedHashMap<String, Integer> same = new LinkedHashMap<String, Integer>(map);
        LinkedHashMap<String, Integer> other = new LinkedHashMap<String, Integer>(map.reversed());
        System.out.println("Other map in reverse order : " + other);
        System.out.println("Check equals with another map (same entries) : " + map.equals(same));          // true
        System.out.println("Check equals with the reverse order map : " + map.equals(other));              // true, order is ignored
        System.out.println("Check equals with an empty map : " + map.equals(new LinkedHashMap<String, Integer>()));   // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + map.getClass());

        // ----------------- Find hashcode of map (hashCode()) sum of hash codes of all entries, so equal maps have equal hash codes -----------------
        System.out.println("Find hashcode of map : " + map.hashCode());
        System.out.println("Hashcode of reverse order map : " + other.hashCode());

        // ----------------- Find number of entries in map (size()) -----------------
        System.out.println("Find number of entries in map : " + map.size());   // 10

        // ----------------- Check whether map is empty (isEmpty()) -----------------
        System.out.println("Check whether map is empty : " + map.isEmpty());

        // ----------------- Remove the first entry and return it (pollFirstEntry()) / the last entry (pollLastEntry()) return null if the map is empty -----------------
        System.out.println("pollFirstEntry() : " + map.pollFirstEntry());   // Ram=82
        System.out.println("pollLastEntry() : " + map.pollLastEntry());     // Vijay=72
        System.out.println("Map after poll methods : " + map);   // {Anu=55, Sita=90, Arun=75, Divya=88, Kavi=65, Priya=85, Hari=70, Mani=60}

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
        System.out.println("entrySet().removeIf(value < 70) : " + map.entrySet().removeIf(en -> en.getValue() < 70));   // true, removes Anu=55 and Kavi=66
        System.out.println("Map after removing through views : " + map);   // {Sita=90, Arun=75, Divya=88, Priya=85}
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
        System.out.println("Map before remove(key, value) : " + map);   // {Sita=90, Arun=75, Divya=88, Kavi=65, Hari=70}

        // ----------------- Remove entry only if the key has the given value (remove(key, value)) returns true if removed -----------------
        System.out.println("remove(\"Hari\", 99) : " + map.remove("Hari", 99));   // false, value does not match
        System.out.println("remove(\"Hari\", 70) : " + map.remove("Hari", 70));   // true
        map.put("Ram", 80);
        System.out.println("Map after remove methods : " + map);   // {Sita=90, Arun=75, Divya=88, Kavi=65, Ram=80}

        // ----------------- Replace value of an existing key (replace(key, value)) returns the old value, or null if the key is not present (nothing is added) -----------------
        System.out.println("replace(\"Arun\", 78) returns old value : " + map.replace("Arun", 78));   // 75
        System.out.println("replace(\"Zed\", 1) returns : " + map.replace("Zed", 1));                  // null, Zed is NOT added

        // ----------------- Replace value only if the key has the given old value (replace(key, oldValue, newValue)) returns true if replaced -----------------
        System.out.println("replace(\"Arun\", 78, 80) : " + map.replace("Arun", 78, 80));   // true
        System.out.println("replace(\"Arun\", 1, 2) : " + map.replace("Arun", 1, 2));       // false

        // ----------------- Replace all values using a function (replaceAll()) here every value gets 5 more -----------------
        map.replaceAll((k, v) -> v + 5);
        System.out.println("After replaceAll() : " + map);   // {Sita=95, Arun=85, Divya=93, Kavi=70, Ram=85}

        // ----------------- computeIfAbsent(key, function) -> if the key is absent, calculates the value and adds it at the end. Returns the value -----------------
        System.out.println("computeIfAbsent(\"Mani\", ...) : " + map.computeIfAbsent("Mani", k -> 60));   // 60, added
        System.out.println("computeIfAbsent(\"Ram\", ...) : " + map.computeIfAbsent("Ram", k -> 1));     // 85, key is present, not changed

        // ----------------- computeIfPresent(key, function) -> if the key is present, calculates the new value. Returns the new value, or null if the key is absent -----------------
        System.out.println("computeIfPresent(\"Ram\", ...) : " + map.computeIfPresent("Ram", (k, v) -> v + 10));   // 95
        System.out.println("computeIfPresent(\"Zed\", ...) : " + map.computeIfPresent("Zed", (k, v) -> v + 10));   // null, nothing happens

        // ----------------- compute(key, function) -> calculates the new value for the key whether it is present or not. If the function returns null, the entry is REMOVED -----------------
        System.out.println("compute(\"Sita\", ...) : " + map.compute("Sita", (k, v) -> (v == null) ? 1 : v + 1));   // 96
        System.out.println("compute(\"Neha\", ...) : " + map.compute("Neha", (k, v) -> (v == null) ? 1 : v + 1));   // 1, Neha is added
        System.out.println("compute(\"Neha\", return null) : " + map.compute("Neha", (k, v) -> null));              // null, Neha is removed

        // ----------------- merge(key, value, function) -> if the key is absent, adds the value. If present, the function combines the old and the new value. If the function returns null, the entry is REMOVED -----------------
        System.out.println("merge(\"Ram\", 3, sum) : " + map.merge("Ram", 3, Integer::sum));       // 98
        System.out.println("merge(\"Hema\", 50, sum) : " + map.merge("Hema", 50, Integer::sum));   // 50, Hema is added
        System.out.println("merge(\"Hema\", 5, sum) : " + map.merge("Hema", 5, Integer::sum));     // 55
        System.out.println("merge(\"Hema\", 0, return null) : " + map.merge("Hema", 0, (oldV, newV) -> null));   // null, Hema is removed
        System.out.println("Map after compute and merge methods : " + map);   // {Sita=96, Arun=85, Divya=93, Kavi=70, Ram=98, Mani=60}

        // ----------------- Display all entries using forEach method (BiConsumer: key and value) -----------------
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
        System.out.println("Map after removing Mani using iterator remove() : " + map);   // {Sita=96, Arun=85, Divya=93, Kavi=70, Ram=98}

        // ----------------- Use stream on entrySet() -----------------
        System.out.println("Entries with marks above 90 using stream() : ");
        map.entrySet().stream().filter(en -> en.getValue() > 90).forEach(System.out::println);   // Sita=96, Divya=93, Ram=98

        System.out.println("Entries sorted by value using stream() : ");
        map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue()).forEach(System.out::println);   // Kavi=70, Arun=85, Divya=93, Sita=96, Ram=98

        System.out.println("Name with the highest marks : " + Collections.max(map.entrySet(), Map.Entry.<String, Integer>comparingByValue()).getKey());   // Ram
        System.out.println("Sum of all marks : " + map.values().stream().mapToInt(Integer::intValue).sum());   // 442

        // ----------------- Sort the map by key (copy to a TreeMap) -----------------
        System.out.println("Sorted by key using TreeMap : " + new TreeMap<String, Integer>(map));   // {Arun=85, Divya=93, Kavi=70, Ram=98, Sita=96}

        // ----------------- Copy map using constructor (keeps the order) -----------------
        LinkedHashMap<String, Integer> copy = new LinkedHashMap<String, Integer>(map);
        System.out.println("Copy of map by constructor : " + copy);

        // ----------------- Copy map using clone() (needs a cast, shallow copy, keeps the order) -----------------
        LinkedHashMap<String, Integer> cl = (LinkedHashMap<String, Integer>)map.clone();
        System.out.println("Copy of LinkedHashMap using clone() : " + cl);

        // ----------------- Keep only some keys using keySet().retainAll() (order is kept) -----------------
        System.out.println("keySet().retainAll() returns : " + copy.keySet().retainAll(Arrays.asList("Ram", "Sita")));   // true
        System.out.println("Copy after keySet().retainAll() : " + copy);   // {Sita=96, Ram=98}

        // ================= ACCESS ORDER (accessOrder = true): every ACCESS moves the entry to the END =================
        // These methods count as an access: get(), getOrDefault(), put() of an existing key, putIfAbsent() of an existing key, replace() when the value is replaced,
        // compute(), computeIfAbsent(), computeIfPresent() and merge(). containsKey(), keySet(), values(), entrySet() and iteration do NOT count
        LinkedHashMap<String, Integer> ao = new LinkedHashMap<String, Integer>(16, 0.75f, true);
        ao.put("A", 1);
        ao.put("B", 2);
        ao.put("C", 3);
        System.out.println("Access order map : " + ao);   // {A=1, B=2, C=3}
        ao.get("A");
        System.out.println("After get(\"A\") : " + ao);                                  // {B=2, C=3, A=1}
        ao.getOrDefault("B", 0);
        System.out.println("After getOrDefault(\"B\", 0) : " + ao);                      // {C=3, A=1, B=2}
        ao.put("C", 30);
        System.out.println("After put(\"C\", 30) : " + ao);                              // {A=1, B=2, C=30}
        ao.putIfAbsent("A", 9);
        System.out.println("After putIfAbsent(\"A\", 9) : " + ao);                       // {B=2, C=30, A=1}
        ao.containsKey("B");
        System.out.println("After containsKey(\"B\") (no change) : " + ao);              // {B=2, C=30, A=1}
        ao.replace("B", 20);
        System.out.println("After replace(\"B\", 20) : " + ao);                          // {C=30, A=1, B=20}
        ao.merge("C", 1, Integer::sum);
        System.out.println("After merge(\"C\", 1, sum) : " + ao);                        // {A=1, B=20, C=31}

        // In access order mode, get() is a structural change, so get() inside a loop gives ConcurrentModificationException
        try
        {
            for(String item : ao.keySet())
            {
                ao.get(item);
                ao.get("A");
            }
        }
        catch(ConcurrentModificationException e)
        {
            System.out.println("get() while looping in access order mode gives : " + e);
        }

        // ================= LRU CACHE using access order and removeEldestEntry() (capacity 3) =================
        LRUCache<String, Integer> cache = new LRUCache<String, Integer>(3);
        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("C", 3);
        System.out.println("Cache : " + cache);                                          // {A=1, B=2, C=3}
        cache.get("A");
        System.out.println("After get(\"A\") : " + cache);                               // {B=2, C=3, A=1}
        cache.put("D", 4);
        System.out.println("After put(\"D\", 4), B (least recently used) is removed : " + cache);   // {C=3, A=1, D=4}
        cache.put("E", 5);
        System.out.println("After put(\"E\", 5), C is removed : " + cache);              // {A=1, D=4, E=5}

        // ================= INSERTION ORDER vs HashMap: WORD COUNT using merge() keeps the order of first appearance =================
        String[] words = {"b", "a", "b", "c", "a", "b"};
        LinkedHashMap<String, Integer> count = new LinkedHashMap<String, Integer>();
        for(String word : words)
        {
            count.merge(word, 1, Integer::sum);
        }
        System.out.println("Word count (order of first appearance) : " + count);   // {b=3, a=2, c=1}  (a HashMap would give {a=2, b=3, c=1})

        // ================= GROUPING using computeIfAbsent() (key = length of name, value = list of names) =================
        LinkedHashMap<Integer, List<String>> byLength = new LinkedHashMap<Integer, List<String>>();
        for(String name : Arrays.asList("Divya", "Ram", "Sita", "Arun"))
        {
            byLength.computeIfAbsent(name.length(), k -> new ArrayList<String>()).add(name);
        }
        System.out.println("Names grouped by length : " + byLength);   // {5=[Divya], 3=[Ram], 4=[Sita, Arun]}

        // ================= NULL KEY (only one) and NULL VALUES (many) are allowed =================
        LinkedHashMap<String, Integer> nullMap = new LinkedHashMap<String, Integer>();
        System.out.println("put(null, 1) returns : " + nullMap.put(null, 1));              // null
        System.out.println("put(null, 2) returns old value : " + nullMap.put(null, 2));    // 1
        System.out.println("get(null) : " + nullMap.get(null));                             // 2
        nullMap.put("A", null);
        System.out.println("get(\"A\") (value is null) : " + nullMap.get("A"));              // null, same as a missing key
        System.out.println("containsKey(\"A\") : " + nullMap.containsKey("A"));              // true, use containsKey() to find if the key is present
        System.out.println("getOrDefault(\"A\", 9) : " + nullMap.getOrDefault("A", 9));      // null, because the key is present with a null value
        System.out.println("Map with null key and null value : " + nullMap + ", size : " + nullMap.size());   // {null=2, A=null}

        // ================= CUSTOM CLASS AS KEY: equals() and hashCode() are needed to find the same key =================
        LinkedHashMap<Student1, String> sm1 = new LinkedHashMap<Student1, String>();
        sm1.put(new Student1("Ram"), "A");
        sm1.put(new Student1("Ram"), "B");
        System.out.println("Key class WITHOUT equals() and hashCode(), size : " + sm1.size());              // 2 (same key not found)
        System.out.println("get(new Student1(\"Ram\")) : " + sm1.get(new Student1("Ram")));                  // null

        LinkedHashMap<Student2, String> sm2 = new LinkedHashMap<Student2, String>();
        sm2.put(new Student2("Ram"), "A");
        sm2.put(new Student2("Ram"), "B");
        System.out.println("Key class WITH equals() and hashCode(), size : " + sm2.size());                 // 1 (value replaced)
        System.out.println("get(new Student2(\"Ram\")) : " + sm2.get(new Student2("Ram")));                  // B

        // ================= SequencedMap REFERENCE (Java 21+) =================
        SequencedMap<String, Integer> sm = new LinkedHashMap<String, Integer>();
        sm.put("X", 1);
        sm.put("Y", 2);
        sm.putFirst("Z", 3);
        System.out.println("SequencedMap reference : " + sm + ", firstEntry : " + sm.firstEntry() + ", lastEntry : " + sm.lastEntry() + ", reversed : " + sm.reversed());   // {Z=3, X=1, Y=2}

        // ================= EMPTY MAP =================
        LinkedHashMap<String, Integer> empty = new LinkedHashMap<String, Integer>();
        System.out.println("firstEntry() on empty map : " + empty.firstEntry());         // null
        System.out.println("pollLastEntry() on empty map : " + empty.pollLastEntry());   // null

        // ================= FAIL-FAST ITERATOR: adding a new key while looping gives ConcurrentModificationException =================
        LinkedHashMap<String, Integer> ff = new LinkedHashMap<String, Integer>();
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
        // map.firstKey(), map.lastKey(), map.floorKey() -> compile error, only in TreeMap. Use firstEntry().getKey() in LinkedHashMap

        // ----------------- Clear all entries in map (clear()) -----------------
        map.clear();
        System.out.println("Clear all entries in map : " + map);
    }
}