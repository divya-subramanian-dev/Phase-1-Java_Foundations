/*
HASHMAP:-
-> HashMap stores data as KEY - VALUE pairs. Each key is UNIQUE. Values can repeat
   Real life example: a phone contact list. The name is the key and the number is the value. One name points to one number
-> It stores any number of data, not fixed size. It grows automatically
-> It prints as pairs within curly brackets {Ram=80, Sita=90}
-> Class hierarchy: HashMap extends AbstractMap. It implements Map, Cloneable and Serializable
   Map is a separate interface. Map does NOT extend Collection or Iterable, nkedHashMap extends HashMap
-> It is available since Java 1.2 (package java.util)
-> HashMap is NOT a Collection, List or Set. So it has no add(), contains(), get(index), first(), last()
-> We can create the object with Map or HashMap reference
   ex: Map<String, Integer> map = new HashMap<>();            -> Map methods
   ex: HashMap<String, Integer> map = new HashMap<>();        -> Map methods + clone()
-> Mention the datatype of key and value while creating the object (generics), otherwise they are treated as Object type
   ex: Map<String, Integer> map = new HashMap<String, Integer>();
-> Must import java.util.HashMap and java.util.Map (and other classes/interfaces we use)
-> HashMap has 4 constructors (and 1 static method):
   HashMap()                                      -> initial capacity 16, load factor 0.75
   HashMap(int initialCapacity)                   -> given initial capacity, load factor 0.75
   HashMap(int initialCapacity, float loadFactor) -> given initial capacity and given load factor
   HashMap(Map m)                                 -> copy all entries of another map
   HashMap.newHashMap(int numMappings)            -> (Java 19+) a map that can hold the given number of entries without resizing
   Capacity must not be negative and load factor must be more than 0, else IllegalArgumentException
-> Methods of Map interface that work in HashMap:
   Add / change : put(), putAll(), putIfAbsent(), replace(key, value), replace(key, oldValue, newValue), replaceAll()
   Read         : get(), getOrDefault(), containsKey(), containsValue(), size(), isEmpty()
   Remove       : remove(key), remove(key, value), clear()
   Views        : keySet(), values(), entrySet()
   Functions    : computeIfAbsent(), computeIfPresent(), compute(), merge(), forEach()
   Other        : equals(), hashCode(), toString(), clone() (HashMap only)
   Static (Java 9+): Map.of(), Map.ofEntries(), Map.entry(), Map.copyOf() (they give immutable maps)
-> Methods NOT available in HashMap:
   add(), contains(), get(index), indexOf(), sort(), subList(), iterator()   (not a Collection or List. Use keySet(), values() or entrySet() for looping)
   getFirst(), getLast(), firstEntry(), lastEntry()                           (only in LinkedHashMap and TreeMap)
   firstKey(), lastKey(), floorKey(), ceilingKey(), headMap(), tailMap()      (only in TreeMap)
-> We can directly print the object: System.out.println(map);
-> Keys are unique. put() with an existing key does NOT add a new entry. It REPLACES the value and returns the old value
-> It allows ONE null key and many null values **
-> It does NOT follow insertion order. The order is decided by the hash codes of the keys and it can change when the map grows
   (For insertion order use LinkedHashMap. For sorted order of keys use TreeMap)
-> It is NOT thread-safe
-> How the same key is found: first by hashCode() and then by equals()
   For our own class as a key we must override BOTH equals() and hashCode(), otherwise the same key is not found
   Use immutable keys (String, Integer etc.)
-> Important return values:
   put(k, v)        -> the OLD value of the key, or null if the key was new
   get(k)           -> the value, or null if the key is absent. It also gives null when the key is present with a null value. Use containsKey() to know the difference
   remove(k)        -> the removed value, or null if the key was absent
   putIfAbsent(k,v) -> the existing value, or null if it added the entry
   getOrDefault(k, d) -> the value, or d if the key is absent. (If the key is present with a null value, it returns null)
-> Methods with a function:
   computeIfAbsent(k, f)  -> if the key is absent (or its value is null), calculates the value with f and adds it. Returns the value
   computeIfPresent(k, f) -> if the key is present, calculates the new value with f(key, oldValue). Returns the new value
   compute(k, f)          -> calculates the new value with f(key, oldValue or null), whether the key is present or not
   merge(k, v, f)         -> if the key is absent, adds v. If present, the new value is f(oldValue, v)
   If f returns null in compute, computeIfPresent or merge, the entry is REMOVED
   computeIfAbsent never changes an existing key, and putIfAbsent also never changes an existing key
   Do not change the same map inside the function of computeIfAbsent or compute. It gives ConcurrentModificationException
   EX word count:      count.merge(word, 1, Integer::sum)
   EX grouping:        map.computeIfAbsent(key, k -> new ArrayList<>()).add(item)
-> Views (keySet, values, entrySet) are LIVE views of the map, not copies
   Removing from a view removes the entry from the map. Adding to a view is NOT allowed (UnsupportedOperationException)
   Map.Entry has getKey(), getValue() and setValue(). setValue() changes the value inside the map
-> equals(): true if the other object is also a Map with the same entries. Order does not matter
-> hashCode(): sum of the hash codes of all entries (each entry hash = key hash XOR value hash)

INTERNAL STORAGE:-
 HashMap stores data as KEY-VALUE pairs.
 Example:
 map.put("Ram", 100);
 map.put("Sita", 200);
 map.put("Arun", 300);

 INTERNAL STRUCTURE
 ------------------
 HashMap
    |
    v
 TABLE (Array of Buckets)

 0  1  2  3  4  5 ... 15

 -> Default Capacity = 16
 ->The table is created only when the first element is inserted.

 NODE STRUCTURE
 --------------
 Each bucket stores Node objects:
    [ hash | key | value | next ]
 hash  = hash value of the key
 key   = map key
 value = mapped value
 next  = next node in collision chain

 EXAMPLE
 -------
 map.put("Ram", 100);
 Assume Ram goes to Bucket 3.
 Bucket 3:
   [1234 | Ram | 100 | null]

 ADDING ANOTHER ELEMENT
 ----------------------
 map.put("Sita", 200);
 Assume Sita goes to Bucket 1.
 Bucket 1:
   [5678 | Sita | 200 | null]

 TABLE NOW
 ---------
 0 -> null
 1 -> [Sita,200]
 2 -> null
 3 -> [Ram,100]
 4 -> null

 BUCKET INDEX CALCULATION
 ------------------------
    index = (table.length - 1) & hash
 Example:
    Capacity = 16
    index = 15 & hash
    hash = 35
    15 & 35 = 3
 Therefore: Key goes to Bucket 3.

 COLLISION
 ---------
    map.put("Arun", 300);
 Assume Arun also goes to Bucket 3.
 Bucket 3:
    [Ram,100] ---> [Arun,300] ---> null
 Both keys share the same bucket. This is called a COLLISION.

 DUPLICATE KEY
 -------------
    map.put("Ram", 500);
 Java finds that key Ram already exists.
 Value gets updated: [Ram,500]
 No new node is created.

 BEFORE:
 Ram -> 100
 AFTER:
 Ram -> 500

 LOAD FACTOR & THRESHOLD
 -----------------------
 Default Capacity    = 16
 Default Load Factor = 0.75
 Threshold: 16 * 0.75 = 12
 When size becomes greater than 12,
 HashMap resizes.

 RESIZE
 ------
 Capacity:
    16 -> 32 -> 64 -> 128 -> ...
 Example:
 After adding 13th element:
    Size = 13
    Threshold = 12
    Resize:
    16 -> 32
    New Threshold:
    32 * 0.75 = 24
 All existing nodes are redistributed
 into the new table.

 TREEIFICATION (Java 8+)
 -----------------------
 If one bucket contains: 8 or more nodes AND Table size >= 64 Linked List becomes a Red-Black Tree.
 Before:
    [A] -> [B] -> [C] -> [D] -> [E] -> [F] -> [G] -> [H]
 After:
          D
        /   \
       B     F
      / \   / \
     A  C  E  G
               \
                H
 Search becomes: O(log n) instead of: O(n)

 containsKey()
 -------------
 map.containsKey("Arun");
 Java:
 1. Calculates hash
 2. Finds bucket
 3. Searches only inside that bucket
 Average Time:  O(1)

 FINAL MEMORY PICTURE
 --------------------

 HashMap
    |
    v
 TABLE
 0 -> null
 1 -> [Sita,200]
 2 -> null
 3 -> [Ram,100]
        |
        v
      [Arun,300]
 4 -> null

 DIFFERENCE FROM HASHSET
 -----------------------
 HashMap:Stores Key + Value
    [hash | key | value | next]
 HashSet: Stores only Element (element becomes the key)
    [hash | key | PRESENT | next]

OPERATIONS (time):-
-> put(), get(), remove(), containsKey(), getOrDefault(), putIfAbsent(), compute methods, merge() -> O(1) on average (O(log n) in the worst case)
-> containsValue()                                  -> O(n)
-> size(), isEmpty()                                -> O(1)
-> looping, forEach(), toString(), clear()          -> O(table size + number of entries)
-> keySet(), values(), entrySet()                   -> O(1) to create the view

ITERATION:-
-> HashMap is not Iterable. We cannot use for-each on the map itself. Use one of these:
   for(String key : map.keySet())                          -> only keys
   for(Integer value : map.values())                       -> only values
   for(Map.Entry<String, Integer> en : map.entrySet())     -> key and value together (best way, no extra get() calls)
   map.forEach((k, v) -> ...)                              -> key and value with a lambda
-> The order is not the insertion order (see above)
-> The iterator is FAIL-FAST. Adding or removing entries while looping (not through the iterator) gives ConcurrentModificationException
   (put() with an existing key only changes the value, so it does not give this exception)
-> To remove while looping, use iterator().remove(), entrySet().removeIf(), keySet().removeIf() or values().removeIf()

REAL TIME USES:-
-> Fast lookup by key: find a student by register number, a product by id, a user by email
-> Word count and frequency count: map.merge(word, 1, Integer::sum)
-> Grouping data: map.computeIfAbsent(key, k -> new ArrayList<>()).add(item)
-> Cache: keep results that were already calculated
-> Remember calculated values (memoization)
-> Joining two sets of data by a common key (like an id)
-> Configuration and settings: name -> value
-> Find duplicates or the first non-repeating character in a string

ADVANTAGE:-
-> get(), put() and remove() are very fast, O(1) on average
-> Not fixed size, grows automatically
-> Allows one null key and many null values
-> Many useful methods: putIfAbsent, getOrDefault, computeIfAbsent, merge etc.
-> Gives the best speed among the maps (HashMap, LinkedHashMap, TreeMap)

DISADVANTAGE:-
-> No order. It does not keep insertion order and it is not sorted
-> More memory than ArrayList (each entry needs a node object and the table has empty buckets)
-> Needs correct equals() and hashCode() in our own key classes
-> Resizing is slow for a big map (every node is placed again)
-> Looping is slower than ArrayList
-> containsValue() is slow, O(n)
-> Changing a mutable key after using it breaks get()
-> Not thread-safe
-> Iterator is fail-fast
-> get() gives null for both "key absent" and "value is null"

NOTE:-
-> Use HashMap when we need fast lookup by key and the order is not needed
-> For insertion order use LinkedHashMap. For sorted keys use TreeMap
-> For a thread-safe map use ConcurrentHashMap (or Collections.synchronizedMap(new HashMap<>())). Hashtable is old and slow
-> ConcurrentHashMap and Hashtable do NOT allow null key or null value
-> Map.of(...) gives an immutable map. It does not allow null, and it does not allow duplicate keys (IllegalArgumentException)
-> Use entrySet() for looping when both key and value are needed. Do not call get() inside a keySet() loop
-> Use putIfAbsent(), computeIfAbsent() and merge() instead of "if (!map.containsKey(k)) map.put(k, v)". They are shorter and do the work in one lookup
-> Use containsKey() to check whether a key is present. Do not use get() != null when null values are possible
-> Methods that are available in Object class and Map interface all work in HashMap class
*/

package com.corejava.c10_collections.MapInterface;

import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.ConcurrentModificationException;

public class HashMapClass
{
    // Key class WITHOUT equals() and hashCode() -> HashMap cannot find the same key again (uses object address)
    static class Student1
    {
        String name;

        Student1(String name)
        {
            this.name = name;
        }
    }

    // Key class WITH equals() and hashCode() -> HashMap finds the same key by name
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
        // ----------------- HashMap constructors (4) + 1 static method -----------------
        // HashMap stores KEY - VALUE pairs. Keys are unique, values can repeat. It is built on an array of buckets (hash table)
        // Default initial capacity is 16 and load factor 0.75. The table is created only on the first put()
        // The order of entries is decided by the hash codes of the keys, NOT by insertion order. So your output order may differ
        // Use Map reference to get Map methods. clone() needs the HashMap reference

        // 1) HashMap() -> initial capacity 16, load factor 0.75
        Map<String, Integer> m1 = new HashMap<String, Integer>();
        System.out.println("HashMap() -> size : " + m1.size());

        // 2) HashMap(int initialCapacity) -> given initial capacity (table size becomes the next power of 2, so 20 becomes 32)
        Map<String, Integer> m2 = new HashMap<String, Integer>(20);
        System.out.println("HashMap(20) -> size : " + m2.size());

        // 3) HashMap(int initialCapacity, float loadFactor) -> table grows when entries > capacity * loadFactor
        Map<String, Integer> m3 = new HashMap<String, Integer>(16, 0.5f);
        for(int i = 1; i <= 6; i++)
        {
            m3.put("N" + i, i);
        }
        System.out.println("HashMap(16, 0.5f) after adding 6 entries : " + m3);   // {N1=1, N2=2, N3=3, N4=4, N5=5, N6=6}

        // 4) HashMap(Map m) -> copy all entries of another map
        Map<String, Integer> src = new HashMap<String, Integer>();
        src.put("Ram", 80);
        src.put("Sita", 90);
        Map<String, Integer> m4 = new HashMap<String, Integer>(src);
        System.out.println("HashMap(Map) : " + m4);   // {Sita=90, Ram=80}

        // 5) HashMap.newHashMap(int numMappings) -> Java 19+, a map that can hold the given number of entries without resizing
        Map<String, Integer> m5 = HashMap.newHashMap(10);
        System.out.println("HashMap.newHashMap(10) -> size : " + m5.size());

        try
        {
            new HashMap<String, Integer>(-1);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("HashMap(-1) gives : " + e);
        }

        // ----------------- Main map for operations (key = name, value = marks) -----------------
        Map<String, Integer> map = new HashMap<String, Integer>();

        // ----------------- Add entry (put()) returns the OLD value of the key, or null if the key is new -----------------
        System.out.println("put(\"Ram\", 80) returns : " + map.put("Ram", 80));   // null
        map.put("Sita", 90);
        map.put("Arun", 75);
        map.put("Divya", 88);
        map.put("Kavi", 65);
        System.out.println("Map entries : " + map);   // {Sita=90, Arun=75, Divya=88, Kavi=65, Ram=80}

        // ----------------- put() with an existing key REPLACES the value and returns the old value. Keys are never duplicated -----------------
        System.out.println("put(\"Ram\", 82) returns old value : " + map.put("Ram", 82));   // 80

        // ----------------- Add all entries of another map (putAll()) -----------------
        Map<String, Integer> extra = new HashMap<String, Integer>();
        extra.put("Priya", 85);
        extra.put("Hari", 70);
        map.putAll(extra);
        System.out.println("After putAll() : " + map);   // {Hari=70, Priya=85, Sita=90, Arun=75, Divya=88, Kavi=65, Ram=82}

        // ----------------- Add entry only if the key is absent (putIfAbsent()) returns the existing value, or null if it added the entry -----------------
        System.out.println("putIfAbsent(\"Ram\", 50) returns : " + map.putIfAbsent("Ram", 50));     // 82, not changed
        System.out.println("putIfAbsent(\"Mani\", 60) returns : " + map.putIfAbsent("Mani", 60));   // null, Mani is added
        System.out.println("After putIfAbsent() : " + map);   // {Hari=70, Priya=85, Sita=90, Arun=75, Divya=88, Kavi=65, Mani=60, Ram=82}

        // ----------------- Display map entries using enhanced for loop on entrySet() -----------------
        System.out.println("Map entries display one by one using entrySet() : ");
        for(Map.Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // ----------------- Display only keys (keySet()) and only values (values()) -----------------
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

        // ----------------- Check whether value is present (containsValue()) slow, O(n), checks all entries -----------------
        System.out.println("containsValue(88) : " + map.containsValue(88));     // true
        System.out.println("containsValue(999) : " + map.containsValue(999));   // false

        // ----------------- Check whether 2 objects are equal (equals()) true if the other object is also a Map with the same entries -----------------
        Map<String, Integer> same = new HashMap<String, Integer>(map);
        System.out.println("Check equals with another map (same entries) : " + map.equals(same));                       // true
        System.out.println("Check equals with an empty map : " + map.equals(new HashMap<String, Integer>()));            // false

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + map.getClass());

        // ----------------- Find hashcode of map (hashCode()) sum of hash codes of all entries, so equal maps have equal hash codes -----------------
        System.out.println("Find hashcode of map : " + map.hashCode());
        System.out.println("Hashcode of same map : " + same.hashCode());

        // ----------------- Find number of entries in map (size()) -----------------
        System.out.println("Find number of entries in map : " + map.size());   // 8

        // ----------------- Check whether map is empty (isEmpty()) -----------------
        System.out.println("Check whether map is empty : " + map.isEmpty());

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
        System.out.println("keySet().remove(\"Mani\") : " + map.keySet().remove("Mani"));   // true, Mani entry is removed from the map
        System.out.println("values().remove(70) : " + map.values().remove(70));             // true, removes the first entry that has value 70 (Hari)
        System.out.println("entrySet().removeIf(value < 70) : " + map.entrySet().removeIf(en -> en.getValue() < 70));   // true, removes Kavi=66
        System.out.println("Map after removing through views : " + map);   // Ram=82, Sita=90, Arun=75, Divya=88, Priya=85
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
        System.out.println("Map before remove(key, value) : " + map);

        // ----------------- Remove entry only if the key has the given value (remove(key, value)) returns true if removed -----------------
        System.out.println("remove(\"Hari\", 99) : " + map.remove("Hari", 99));   // false, value does not match
        System.out.println("remove(\"Hari\", 70) : " + map.remove("Hari", 70));   // true
        System.out.println("Map after remove methods : " + map);   // Ram=82, Sita=90, Arun=75, Divya=88, Kavi=65

        // ----------------- Replace value of an existing key (replace(key, value)) returns the old value, or null if the key is not present (nothing is added) -----------------
        System.out.println("replace(\"Arun\", 78) returns old value : " + map.replace("Arun", 78));   // 75
        System.out.println("replace(\"Zed\", 1) returns : " + map.replace("Zed", 1));                  // null, Zed is NOT added

        // ----------------- Replace value only if the key has the given old value (replace(key, oldValue, newValue)) returns true if replaced -----------------
        System.out.println("replace(\"Arun\", 78, 80) : " + map.replace("Arun", 78, 80));   // true
        System.out.println("replace(\"Arun\", 1, 2) : " + map.replace("Arun", 1, 2));       // false

        // ----------------- Replace all values using a function (replaceAll()) here every value gets 5 more -----------------
        map.replaceAll((k, v) -> v + 5);
        System.out.println("After replaceAll() : " + map);   // Ram=87, Sita=95, Arun=85, Divya=93, Kavi=70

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
        System.out.println("Map after compute and merge methods : " + map);   // Ram=100, Sita=96, Arun=85, Divya=93, Kavi=70, Mani=60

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
        System.out.println("Map after removing Mani using iterator remove() : " + map);   // Ram=100, Sita=96, Arun=85, Divya=93, Kavi=70

        // ----------------- Use stream on entrySet() -----------------
        System.out.println("Entries with marks above 90 using stream() : ");
        map.entrySet().stream().filter(en -> en.getValue() > 90).forEach(System.out::println);

        System.out.println("Entries sorted by value using stream() : ");
        map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue()).forEach(System.out::println);   // Kavi=70, Arun=85, Divya=93, Sita=96, Ram=100

        System.out.println("Name with the highest marks : " + Collections.max(map.entrySet(), Map.Entry.<String, Integer>comparingByValue()).getKey());   // Ram
        System.out.println("Sum of all marks : " + map.values().stream().mapToInt(Integer::intValue).sum());   // 444

        // ----------------- Sort the map by key (copy to a TreeMap) -----------------
        System.out.println("Sorted by key using TreeMap : " + new TreeMap<String, Integer>(map));   // {Arun=85, Divya=93, Kavi=70, Ram=100, Sita=96}

        // ----------------- Copy map using constructor (works with Map reference) -----------------
        Map<String, Integer> copy = new HashMap<String, Integer>(map);
        System.out.println("Copy of map by constructor : " + copy);

        // ----------------- Copy map using clone() (works only with HashMap reference, needs a cast, shallow copy) -----------------
        HashMap<String, Integer> hm = new HashMap<String, Integer>(map);
        HashMap<String, Integer> cl = (HashMap<String, Integer>)hm.clone();
        System.out.println("Copy of HashMap using clone() : " + cl);

        // ----------------- Keep only some keys using keySet().retainAll() -----------------
        System.out.println("keySet().retainAll() returns : " + copy.keySet().retainAll(Arrays.asList("Ram", "Sita")));   // true
        System.out.println("Copy after keySet().retainAll() : " + copy);   // {Sita=96, Ram=100}

        // ================= WORD COUNT using merge() =================
        String[] words = {"a", "b", "a", "c", "b", "a"};
        Map<String, Integer> count = new HashMap<String, Integer>();
        for(String word : words)
        {
            count.merge(word, 1, Integer::sum);
        }
        System.out.println("Word count : " + count);   // {a=3, b=2, c=1}

        // ================= GROUPING using computeIfAbsent() (key = length of name, value = list of names) =================
        Map<Integer, List<String>> byLength = new HashMap<Integer, List<String>>();
        for(String name : Arrays.asList("Ram", "Sita", "Arun", "Divya"))
        {
            byLength.computeIfAbsent(name.length(), k -> new ArrayList<String>()).add(name);
        }
        System.out.println("Names grouped by length : " + byLength);   // {3=[Ram], 4=[Sita, Arun], 5=[Divya]}

        // ================= NULL KEY (only one) and NULL VALUES (many) are allowed =================
        Map<String, Integer> nullMap = new HashMap<String, Integer>();
        System.out.println("put(null, 1) returns : " + nullMap.put(null, 1));     // null
        System.out.println("put(null, 2) returns old value : " + nullMap.put(null, 2));   // 1
        System.out.println("get(null) : " + nullMap.get(null));                    // 2
        nullMap.put("A", null);
        System.out.println("get(\"A\") (value is null) : " + nullMap.get("A"));      // null, same as a missing key
        System.out.println("containsKey(\"A\") : " + nullMap.containsKey("A"));      // true, use containsKey() to find if the key is present
        System.out.println("getOrDefault(\"A\", 9) : " + nullMap.getOrDefault("A", 9));   // null, because the key is present with a null value
        System.out.println("Map with null key and null value : " + nullMap + ", size : " + nullMap.size());

        // ================= CUSTOM CLASS AS KEY: equals() and hashCode() are needed to find the same key =================
        Map<Student1, String> sm1 = new HashMap<Student1, String>();
        sm1.put(new Student1("Ram"), "A");
        sm1.put(new Student1("Ram"), "B");
        System.out.println("Key class WITHOUT equals() and hashCode(), size : " + sm1.size());              // 2 (same key not found)
        System.out.println("get(new Student1(\"Ram\")) : " + sm1.get(new Student1("Ram")));                  // null

        Map<Student2, String> sm2 = new HashMap<Student2, String>();
        sm2.put(new Student2("Ram"), "A");
        sm2.put(new Student2("Ram"), "B");
        System.out.println("Key class WITH equals() and hashCode(), size : " + sm2.size());                 // 1 (value replaced)
        System.out.println("get(new Student2(\"Ram\")) : " + sm2.get(new Student2("Ram")));                  // B

        // ================= IMMUTABLE MAPS (Java 9+): Map.of(), Map.copyOf(), Map.entry() =================
        Map<String, Integer> im = Map.of("A", 1, "B", 2);
        System.out.println("Map.of() -> get(\"A\") : " + im.get("A") + ", size : " + im.size());
        try
        {
            im.put("C", 3);
        }
        catch(UnsupportedOperationException e)
        {
            System.out.println("put() on Map.of() gives : " + e);
        }
        Map<String, Integer> imCopy = Map.copyOf(map);
        System.out.println("Map.copyOf() -> size : " + imCopy.size());
        Map.Entry<String, Integer> oneEntry = Map.entry("X", 1);
        System.out.println("Map.entry() -> " + oneEntry.getKey() + "=" + oneEntry.getValue());

        // ================= FAIL-FAST ITERATOR: adding a new key while looping gives ConcurrentModificationException =================
        Map<String, Integer> ff = new HashMap<String, Integer>();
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
        // map.firstKey(), map.floorKey() -> compile error, only in TreeMap

        // ----------------- Clear all entries in map (clear()) -----------------
        map.clear();
        System.out.println("Clear all entries in map : " + map);
    }
}
