/*
HASHTABLE
=========

OVERVIEW
--------
• Hashtable is a LEGACY Map implementation available since Java 1.0.
• Stores data as KEY-VALUE pairs.
• Keys are UNIQUE.
• Values can be DUPLICATED.
• Hashtable is synchronized (thread-safe).
• HashMap came later (Java 1.2) and is generally preferred unless synchronization is required.

CLASS HIERARCHY
---------------
Object
  |
Dictionary (Legacy Abstract Class)
  |
Hashtable<K,V>

Implements:
• Map
• Cloneable
• Serializable

INTERNAL STORAGE
----------------
• Hashtable uses Hashing + Array of Buckets.
• Similar to HashMap.
• Data is stored in Entry objects.

TABLE
-----
Bucket 0
Bucket 1
Bucket 2
...
Bucket N

• Each location in the table is called a BUCKET.

ENTRY STRUCTURE
---------------
[ hash | key | value | next ]

• hash  -> Hash value of key
• key   -> Map key
• value -> Mapped value
• next  -> Next entry in collision chain

EXAMPLE
-------
map.put("Ram", 80);
map.put("Sita", 90);
map.put("Arun", 75);

TABLE

Bucket 1 -> [Sita=90]

Bucket 3 -> [Ram=80] -> [Arun=75]

Bucket 5 -> null

COLLISION
---------
• Two different keys may go to the same bucket.
• This is called Collision.

Example:

Bucket 3

[Ram=80] -> [Arun=75] -> null

DUPLICATE KEY
-------------
map.put("Ram", 100);

Before:
Ram=80

After:
Ram=100

• Existing value is replaced.
• No new Entry is created.

DEFAULT SETTINGS
----------------
• Initial Capacity = 11
• Default Load Factor = 0.75

THRESHOLD
---------
threshold = capacity × loadFactor

Example:

11 × 0.75 = 8.25 ≈ 8

• When the number of entries exceeds the threshold, Hashtable resizes.

RESIZE
------
Formula:

newCapacity = (oldCapacity × 2) + 1

Examples:

11 -> 23
23 -> 47
47 -> 95

HashMap:

16 -> 32 -> 64 -> 128

HASHING
-------
index = (hash & 0x7FFFFFFF) % table.length

Example:

hash = 35
table.length = 11

index = 35 % 11
index = 2

• Entry goes to Bucket 2.

NULL HANDLING
-------------
• NULL key NOT allowed.
• NULL value NOT allowed.

Example:

map.put(null, 100);
-> NullPointerException

map.put("A", null);
-> NullPointerException

THREAD SAFETY
-------------
• All public methods are synchronized.

Example:

public synchronized V put(...)
public synchronized V get(...)

Therefore:

• Thread-safe
• Slower than HashMap

COMMON METHODS
--------------

ADD / UPDATE
• put()
• putAll()
• putIfAbsent()
• replace()
• replace(key, value)
• replace(key, oldValue, newValue)
• replaceAll()

READ
• get()
• getOrDefault()
• containsKey()
• containsValue()
• contains()          // Legacy method
• size()
• isEmpty()

REMOVE
• remove(key)
• remove(key, value)
• clear()

COMPUTATION
• compute()
• computeIfAbsent()
• computeIfPresent()
• merge()

ITERATION
• keySet()
• values()
• entrySet()
• forEach()

OTHER
• clone()
• equals()
• hashCode()
• toString()

ITERATION
---------
Only Keys:

for(String k : map.keySet())

Only Values:

for(Integer v : map.values())

Key + Value:

for(Map.Entry<String,Integer> e : map.entrySet())
{
    System.out.println(e.getKey() + " -> " + e.getValue());
}

ENUMERATION (LEGACY)
--------------------
Keys:

Enumeration<String> e = map.keys();

while(e.hasMoreElements())
{
    System.out.println(e.nextElement());
}

Values:

Enumeration<Integer> e = map.elements();

while(e.hasMoreElements())
{
    System.out.println(e.nextElement());
}

PERFORMANCE
-----------
• put()           -> O(1) Average
• get()           -> O(1) Average
• remove()        -> O(1) Average
• containsKey()   -> O(1) Average
• containsValue() -> O(n)
• size()          -> O(1)
• isEmpty()       -> O(1)

ADVANTAGES
----------
✓ Thread-safe
✓ Fast lookup
✓ Supports Enumeration
✓ Simple synchronized Map
✓ Good for legacy applications

DISADVANTAGES
-------------
✗ No null key
✗ No null value
✗ Slower than HashMap
✗ Legacy class
✗ Entire object locked for every operation
✗ Poor scalability in multithreading

HASHMAP vs HASHTABLE
--------------------

HashMap
~~~~~~~
• Thread-safe      : No
• Null Key         : Yes (1)
• Null Values      : Yes (Many)
• Initial Capacity : 16
• Faster           : Yes

Hashtable
~~~~~~~~~
• Thread-safe      : Yes
• Null Key         : No
• Null Values      : No
• Initial Capacity : 11
• Faster           : No

WHEN TO USE
-----------
Use HashMap:
• Most applications

Use ConcurrentHashMap:
• Modern multithreaded applications

Use Hashtable:
• Legacy project maintenance
• Old APIs requiring Hashtable

INTERNAL MEMORY PICTURE
-----------------------

Hashtable
    |
    v
TABLE (Buckets)

0 -> null

1 -> [Sita=90]

2 -> null

3 -> [Ram=80]
       |
       v
    [Arun=75]

4 -> null
*/

package com.corejava.c10_collections.MapInterface;

import java.util.Hashtable;
import java.util.Enumeration;

public class HashTableClass
{
    @SuppressWarnings("unchecked")
    public static void main(String[] args)
    {
        // ================= Constructors =================

        Hashtable<String,Integer> table = new Hashtable<String,Integer>();
        System.out.println("Empty Hashtable : " + table);

        Hashtable<String,Integer> table2 = new Hashtable<String,Integer>(20);
        System.out.println("Hashtable with initial capacity: " + table2);

        Hashtable<String,Integer> table3 = new Hashtable<String,Integer>(20,0.75f);
        System.out.println("Hashtable with initial capacity and loadfactor: " + table3);

        System.out.println();

        // ================= put() =================

        table.put("Ram",80);
        table.put("Sita",90);
        table.put("Arun",75);
        table.put("Divya",88);
        System.out.println("After put() : " + table);

        // Existing key -> value replaced
        System.out.println("put(\"Ram\",85) returns old value : " + table.put("Ram",85) );
        System.out.println("After replacing Ram : " + table);
        System.out.println();

        // ================= get() =================
        System.out.println("get(\"Sita\") : " + table.get("Sita"));
        System.out.println("get(\"XYZ\") : " + table.get("XYZ"));
        System.out.println();

        // ================= getOrDefault() =================
        System.out.println("getOrDefault(\"XYZ\",0) : "+ table.getOrDefault("XYZ",0));
        System.out.println();

        // ================= putIfAbsent() =================
        System.out.println("putIfAbsent(\"Ram\",100) : "+ table.putIfAbsent("Ram",100));
        System.out.println("putIfAbsent(\"Mani\",60) : "+ table.putIfAbsent("Mani",60));
        System.out.println("After putIfAbsent() : "+ table);
        System.out.println();

        // ================= containsKey() =================
        System.out.println("containsKey(\"Divya\") : "+ table.containsKey("Divya"));

        // ================= containsValue() =================
        System.out.println("containsValue(90) : "+ table.containsValue(90));
        System.out.println();

        // ================= size() =================
        System.out.println("size() : "+ table.size());

        // ================= isEmpty() =================
        System.out.println("isEmpty() : "+ table.isEmpty());
        System.out.println();

        // ================= remove(key) =================
        System.out.println("remove(\"Mani\") : "+ table.remove("Mani"));
        System.out.println("After remove() : "+ table);
        System.out.println();

        // ================= remove(key,value) =================
        System.out.println("remove(\"Ram\",999) : "+ table.remove("Ram",999));
        System.out.println("remove(\"Ram\",85) : "+ table.remove("Ram",85));
        System.out.println("After remove(key,value) : "+ table);
        table.put("Ram",85);
        System.out.println();

        // ================= replace() =================
        System.out.println("replace(\"Ram\",95) : "+ table.replace("Ram",95));
        System.out.println(table);
        System.out.println();

        // ================= replace(old,new) =================
        System.out.println("replace(\"Ram\",95,99) : "+ table.replace("Ram",95,99));
        System.out.println(table);
        System.out.println();

        // ================= replaceAll() =================
        table.replaceAll((k,v) -> v + 5);
        System.out.println("After replaceAll() : "+ table);
        System.out.println();

        // ================= computeIfAbsent() =================
        table.computeIfAbsent( "Kavi",k -> 65);
        System.out.println("After computeIfAbsent() : "+ table);
        System.out.println();

        // ================= computeIfPresent() =================
        table.computeIfPresent("Divya",(k,v) -> v + 10);
        System.out.println("After computeIfPresent() : "+ table);
        System.out.println();

        // ================= compute() =================
        table.compute("Ram",(k,v) -> v + 1);
        System.out.println("After compute() : " + table);
        System.out.println();

        // ================= merge() =================
        table.merge("Ram",10,Integer::sum);
        System.out.println( "After merge() : "+ table);
        System.out.println();

        // ================= keySet() =================
        System.out.println("keySet() : "+ table.keySet());

        // ================= values() =================
        System.out.println("values() : " + table.values());

        // ================= entrySet() =================
        System.out.println("entrySet() : "+ table.entrySet());
        System.out.println();

        // ================= forEach() =================
        System.out.println("forEach() output : ");
        table.forEach( (k,v) ->System.out.println(k + " -> " + v));
        System.out.println();

        // ================= Enumeration =================
        System.out.println("Enumeration of keys : ");
        Enumeration<String> keys =table.keys();
        while(keys.hasMoreElements())
        {
            System.out.println(
                    keys.nextElement()
            );
        }
        System.out.println();
        System.out.println(
                "Enumeration of values : "
        );

        Enumeration<Integer> values =table.elements();
        while(values.hasMoreElements())
        {
            System.out.println(
                    values.nextElement()
            );
        }
        System.out.println();

        // ================= hashCode() =================
        System.out.println("hashCode() : "+ table.hashCode() );
        System.out.println();

        // ================= clone() =================
        Hashtable<String,Integer> copy = (Hashtable<String,Integer>)table.clone();
        System.out.println("clone() : " + copy);
        System.out.println();

        // ================= equals() =================
        System.out.println("equals(copy) : "+ table.equals(copy));
        System.out.println();

        // ================= Null Key / Value =================
        try
        {
            table.put(null,100);
        }
        catch(NullPointerException e)
        {
            System.out.println("put(null,100) : " + e);
        }
        try
        {
            table.put("A",null);
        }
        catch(NullPointerException e)
        {
            System.out.println("put(\"A\",null) : "+ e);
        }
        System.out.println();

        // ================= clear() =================
        table.clear();
        System.out.println("After clear() : "+ table);
        System.out.println("isEmpty() : "+ table.isEmpty());
    }
}