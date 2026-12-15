/*
VECTOR:-
-> It stores any number of data, not fixed size (same as ArrayList)
-> It prints as a list within square brackets [2,3,4,5]
-> Vector class implements List interface (also RandomAccess, Cloneable, Serializable). It extends AbstractList class
-> It is a legacy class (from Java 1.0). Later it was added to the Collections Framework in Java 1.2
-> We can create the object with List, Collection or Vector reference
   ex: List<Integer> list = new Vector<>();       -> only List methods
   ex: Vector<Integer> list = new Vector<>();     -> List + Vector own methods (addElement, elementAt, etc.)
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: List<Integer> list = new Vector<Integer>();
-> Must import java.util.Vector (and other classes/interfaces we use)
-> Vector has 4 constructors:
   Vector()                                -> capacity 10
   Vector(int initialCapacity)             -> given capacity
   Vector(int initialCapacity, int capacityIncrement) -> given capacity and given growth size
   Vector(Collection c)                    -> copy elements from another collection
-> Vector has all List methods: add(), remove(), get(), indexOf(), contains(), set(), size(), clear() etc.
-> It also has old legacy methods: addElement(), elementAt(), firstElement(), lastElement(),
   insertElementAt(), removeElement(), removeElementAt(), removeAllElements(), setElementAt(), elements(), capacity()
-> We can directly print the object: System.out.println(list);
-> It allows duplicate elements
-> It allows null elements
-> It follows insertion order
-> It is THREAD-SAFE (synchronized). Only one thread can use a method at a time

INTERNAL STORAGE:-
-> Vector stores data in a normal array inside (same as ArrayList). Capacity means the size of the inside array. Size means how many elements you actually added.
-> Difference from ArrayList: the array of 10 slots is created immediately when we create the object
   EX: Vector<String> v = new Vector<>();
   At this point, the inside array already has 10 slots (capacity = 10, size = 0)
   v.add("A");
   Index:  0    1    2    3    4    5    6    7    8    9
          [ A ][ - ][ - ][ - ][ - ][ - ][ - ][ - ][ - ][ - ]
   Capacity = 10
   Size = 1
-> When 10 capacity is full
        Calculate new capacity: 10 * 2 = 20   (it DOUBLES, ArrayList grows only 1.5x)
        Create a new array of length 20
        Copy all 10 old elements into the new array
        Add the new element 11
        The old array is thrown away (garbage collected)
-> Next growth: 20 becomes 40, then 40 becomes 80, and so on.
-> If we give capacityIncrement, it grows by that fixed number instead of doubling
   EX: new Vector<>(10, 5)  -> 10 becomes 15, then 20, then 25 ...
-> Every method is synchronized, so each method takes a lock and releases it. This is the reason Vector is slower than ArrayList

ENUMERATION (only in legacy classes):-
-> Old way to loop through elements. Methods: hasMoreElements() and nextElement()
   EX: Enumeration<String> e = v.elements();
       while (e.hasMoreElements())
       {
           System.out.println(e.nextElement());
       }
-> Enumeration has no remove() method. Iterator has remove(), so Iterator is preferred now
-> Vector also supports iterator(), listIterator() and forEach() like ArrayList

ADVANTAGE:-
-> Thread-safe, so many threads can use it without extra code
-> Random access is fast, get(index) is O(1) (same as ArrayList)
-> Not fixed size, grows automatically

DISADVANTAGE:-
-> Slower than ArrayList because of synchronization (even in single thread programs)
-> Insert/remove in the middle shifts all elements after it, takes more time
-> Doubling the capacity can waste memory
-> Legacy class, so not preferred in new projects
-> Thread-safe only for single methods. Combined operations (check then add) still need our own synchronization

NOTE:-
-> In new projects use ArrayList for single thread
-> For multi thread use Collections.synchronizedList(new ArrayList<>()) or CopyOnWriteArrayList
-> Stack class extends Vector class, so all Vector methods work in Stack
*/

package com.corejava.c10_collections.ListInterface;

import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Vector;
import java.util.Iterator;
import java.util.Enumeration;
import java.util.Arrays;

public class VectorClass
{
    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        // ----------------- Vector constructors -----------------
        // 1) Vector() -> default capacity 10 (array of 10 slots is created immediately)
        Vector<String> list = new Vector<String>();
        System.out.println("Vector() -> capacity : " + list.capacity() + ", size : " + list.size());

        // 2) Vector(int initialCapacity)
        Vector<String> v1 = new Vector<String>(20);
        System.out.println("Vector(20) -> capacity : " + v1.capacity());

        // 3) Vector(int initialCapacity, int capacityIncrement) -> grows by fixed number, not double
        Vector<String> v2 = new Vector<String>(5, 3);
        for(int i = 1; i <= 6; i++)
        {
            v2.add("N" + i);
        }
        System.out.println("Vector(5,3) after adding 6 elements -> capacity : " + v2.capacity());   // 5 -> 8

        // 4) Vector(Collection c) -> copy elements of another collection
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");
        Vector<String> v3 = new Vector<String>(list1);
        System.out.println("Vector(Collection) : " + v3);

        // ----------------- Add element to vector (add()) -----------------
        list.add("Ram");
        list.add("Sita");
        list.add("Arun");
        list.add("Divya");
        list.add("Ram");
        list.add("Kavi");
        System.out.println("Vector elements in list : " + list);

        // ----------------- Add element at given index position (add(index, element)) -----------------
        list.add(2, "Mani");
        System.out.println("Add element at index 2 : " + list);

        // ----------------- Add all elements of another collection (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        list.addAll(extra);
        System.out.println("Add all elements of another collection : " + list);

        // ----------------- Add all elements of another collection from given index (addAll(index, collection)) -----------------
        List<String> more = new ArrayList<String>();
        more.add("Meena");
        more.add("Kumar");
        list.addAll(1, more);
        System.out.println("Add all elements from index 1 : " + list);
        System.out.println("Size : " + list.size() + ", Capacity : " + list.capacity());   // 11 elements, capacity doubled 10 -> 20

        // ----------------- Add element at ending position (addElement()) legacy method -----------------
        list.addElement("Vijay");
        System.out.println("Add element at ending position using addElement() : " + list);

        // ----------------- Add element at given index (insertElementAt(element, index)) legacy method -----------------
        list.insertElementAt("Anu", 0);
        System.out.println("Add element at index 0 using insertElementAt() : " + list);

        // ----------------- Add new element at starting position (addFirst()) - Java 21+ -----------------
        list.addFirst("Raja");
        System.out.println("Add new element at starting position : " + list);

        // ----------------- Add new element at ending position (addLast()) - Java 21+ -----------------
        list.addLast("Selvi");
        System.out.println("Add new element at ending position : " + list);

        // ----------------- Display vector elements using enhanced for loop(one by one) -----------------
        System.out.println("Vector elements display one by one using enhanced for loop : ");
        for(String name : list)
        {
            System.out.println(name);
        }

        // ----------------- Checking whether element present in vector (contains()) -----------------
        System.out.println("Checking whether element present in vector : " + list.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + list.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) -----------------
        System.out.println("Check whether 2 objects are equal : " + list.equals(list1));

        // ----------------- Get element based on index given (get()) -----------------
        System.out.println("Get element based on index given : " + list.get(3));

        // ----------------- Get element based on index given (elementAt()) legacy method -----------------
        System.out.println("Get element based on index using elementAt() : " + list.elementAt(4));

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + list.getClass());

        // ----------------- Get the first element in vector (firstElement()) legacy method -----------------
        System.out.println("Get the first element using firstElement() : " + list.firstElement());

        // ----------------- Get the last element in vector (lastElement()) legacy method -----------------
        System.out.println("Get the last element using lastElement() : " + list.lastElement());

        // ----------------- Get the first element in vector (getFirst()) - Java 21+ -----------------
        System.out.println("Get the first element in vector : " + list.getFirst());

        // ----------------- Get the last element in vector (getLast()) - Java 21+ -----------------
        System.out.println("Get the last element in vector : " + list.getLast());

        // ----------------- Find hashcode of vector (hashCode()) -----------------
        System.out.println("Find hashcode of vector : " + list.hashCode());

        // ----------------- Find index position of element in vector (indexOf()) -----------------
        System.out.println("Find index position of element in vector : " + list.indexOf("Arun"));

        // ----------------- Find index position of element searching from given index (indexOf(element, index)) -----------------
        System.out.println("Find index of Ram searching from index 3 : " + list.indexOf("Ram", 3));

        // ----------------- Find index pos of last occurrence of given element (lastIndexOf()) -----------------
        System.out.println("Find index pos of last occurrence of given element : " + list.lastIndexOf("Ram"));

        // ----------------- Find index of last occurrence searching backward from given index (lastIndexOf(element, index)) -----------------
        System.out.println("Find last index of Ram searching backward from index 8 : " + list.lastIndexOf("Ram", 8));

        // ----------------- Find number of elements in vector (size()) -----------------
        System.out.println("Find number of elements in vector : " + list.size());

        // ----------------- Find capacity (size of inside array) of vector (capacity()) -----------------
        System.out.println("Find capacity of vector : " + list.capacity());

        // ----------------- Check whether vector is empty (isEmpty()) -----------------
        System.out.println("Check whether vector is empty : " + list.isEmpty());

        // ----------------- Replace element at given index (set()) returns old element -----------------
        System.out.println("Replace element at index 1 (old element) : " + list.set(1, "Suresh"));

        // ----------------- Replace element at given index (setElementAt(element, index)) legacy method, returns nothing -----------------
        list.setElementAt("Bala", 0);
        System.out.println("List after set() and setElementAt() : " + list);

        // ----------------- Get a part of vector (subList()) from index 2 to 5 (5 not included) -----------------
        System.out.println("Get part of vector using subList(2,5) : " + list.subList(2, 5));

        // ----------------- Remove elements at specified index position (remove(index)) -----------------
        System.out.println("Remove elements at specified index position : " + list.remove(3));

        // ----------------- Remove given element (remove(Object)) removes first occurrence, returns true -----------------
        System.out.println("Remove given element : " + list.remove("Hari"));

        // ----------------- Remove given element (removeElement()) legacy method, returns true -----------------
        System.out.println("Remove given element using removeElement() : " + list.removeElement("Kumar"));

        // ----------------- Remove element at given index (removeElementAt()) legacy method, returns nothing -----------------
        list.removeElementAt(0);
        System.out.println("List after removeElementAt(0) : " + list);

        // ----------------- Remove elements at starting position (removeFirst()) - Java 21+ -----------------
        System.out.println("Remove elements at starting position : " + list.removeFirst());

        // ----------------- Remove elements at ending position (removeLast()) - Java 21+ -----------------
        System.out.println("Remove elements at ending position : " + list.removeLast());
        System.out.println("List after remove methods : " + list);

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with V : " + list.removeIf(name -> name.startsWith("V")));
        System.out.println("List after removeIf : " + list);

        // ----------------- Reverse the elements in vector (reversed()) - Java 21+ -----------------
        System.out.println("Reverse the elements in vector : " + list.reversed());

        // ----------------- Sort the elements (sort()) null means natural order (A to Z) -----------------
        list.sort(null);
        System.out.println("Sort the elements in A to Z : " + list);

        // ----------------- Convert vector to String (toString()) -----------------
        System.out.println("Convert vector to String : " + list.toString());

        // ----------------- Convert vector to Array (toArray()) -----------------
        Object[] arr = list.toArray();
        System.out.println("Convert vector to Array : " + Arrays.toString(arr));

        // ----------------- Convert vector to String Array (toArray(new String[0])) -----------------
        String[] strArr = list.toArray(new String[0]);
        System.out.println("Convert vector to String Array : " + Arrays.toString(strArr));

        // ----------------- Copy elements of vector into given array (copyInto()) legacy method -----------------
        String[] copyArr = new String[list.size()];
        list.copyInto(copyArr);
        System.out.println("Copy elements into array using copyInto() : " + Arrays.toString(copyArr));

        // ----------------- Copy vector (clone()) -----------------
        Vector<String> copy = (Vector<String>)list.clone();
        System.out.println("Copy of vector using clone() : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) -----------------
        copy.removeAll(list1);
        System.out.println("Remove all common elements with list1 : " + copy);

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original list is not changed
        // filter(),map() these methods only used with stream() method 
        // also use toList() , foreach() methods to display stream output
        System.out.println("Names starting with R using stream() : ");
        list.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Increase capacity (ensureCapacity()) -----------------
        list.ensureCapacity(50);
        System.out.println("Capacity after ensureCapacity(50) : " + list.capacity());

        // ----------------- Reduce capacity to current size (trimToSize()) -----------------
        list.trimToSize();
        System.out.println("Capacity after trimToSize() : " + list.capacity() + ", size : " + list.size());

        // ----------------- Change size of vector (setSize()) bigger size adds null, smaller size removes extra elements -----------------
        Vector<String> temp = new Vector<String>(list);
        temp.setSize(10);
        System.out.println("setSize(10) adds null : " + temp);
        temp.setSize(3);
        System.out.println("setSize(3) removes extra elements : " + temp);

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if list changed -----------------
        System.out.println("Keep only common elements with list1 : " + list.retainAll(list1));
        System.out.println("List after retainAll : " + list);

        // ----------------- Replace all elements with result of expression (replaceAll()) -----------------
        list.replaceAll(name -> name.toUpperCase());
        System.out.println("Replace all elements with result of expression : " + list);

        // ----------------- Iterate elements in vector using iterator() -----------------
        System.out.println("Iterate elements in vector using iterator() : ");
        Iterator<String> it = list.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Iterate elements in vector using listIterator() -----------------
        System.out.println("Iterate elements in vector using listIterator() : ");
        ListIterator<String> it1 = list.listIterator();
        System.out.println("Move forward :");
        while(it1.hasNext())
        {
            System.out.println(it1.next());
        }
        System.out.println("Move backward :");
        while(it1.hasPrevious())
        {
            System.out.println(it1.previous());
        }

        // ----------------- Iterate elements in vector using Enumeration (elements()) legacy way -----------------
        System.out.println("Iterate elements in vector using Enumeration : ");
        Enumeration<String> en = list.elements();
        while(en.hasMoreElements())
        {
            System.out.println(en.nextElement());
        }

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        list.forEach(x -> System.out.println(x));

        // ----------------- Remove all elements in vector (removeAllElements()) legacy method -----------------
        copy.removeAllElements();
        System.out.println("Remove all elements using removeAllElements() : " + copy);

        // ----------------- Clear all elements in vector (clear()) -----------------
        list.clear();
        System.out.println("Clear all elements in vector : " + list);
    }
}