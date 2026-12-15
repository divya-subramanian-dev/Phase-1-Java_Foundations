/*
LINKEDLIST:-
-> It stores any number of data, not fixed size (same as ArrayList)
-> It prints as a list within square brackets [2,3,4,5]
-> LinkedList class implements List and Deque interfaces. List extends Collection, Deque extends Queue, Queue extends Collection
-> Deque means "double ended queue", we can add/remove from both start and end
-> We can create the object with List, Queue, Deque or LinkedList reference
   ex: List<Integer> list = new LinkedList<>();       -> only List methods
   ex: LinkedList<Integer> list = new LinkedList<>(); -> List + Deque methods (addFirst, addLast, etc.)
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: List<Integer> list = new LinkedList<Integer>();
-> Must import java.util.LinkedList (and other classes/interfaces we use)
-> LinkedList has many methods: add(), addFirst(), addLast(), remove(), removeFirst(), removeLast(),
   get(index), getFirst(), getLast(), indexOf(), peek(), poll(), push(), pop(), toArray() etc.
-> We can directly print the object: System.out.println(list);
-> It allows duplicate elements
-> It allows null elements
-> It follows insertion order
-> It is not thread-safe

INTERNAL STORAGE:-
-> LinkedList stores data in nodes, not in an array. It is a doubly linked list.
-> Each node has 3 parts: previous address, data, next address
   Node:  [ prev | data | next ]
-> LinkedList keeps 2 references: first (head) and last (tail), and also size
-> No default capacity, no resizing. Each add() creates one new node.
   EX: List<String> list = new LinkedList<>();
   list.add("A");
   list.add("B");
   list.add("C");

   null <- [ null | A | next ] <-> [ prev | B | next ] <-> [ prev | C | null ] -> null
             ^ first                                          ^ last

-> Add at end: create a new node, connect it with the last node, update last. Very fast, no copying.
-> Add at start (addFirst): create a new node, connect it with the first node, update first. Very fast.
-> Insert in middle:
        Find the position node (walk node by node)
        Create the new node
        Change the prev and next addresses of the neighbour nodes
        No shifting of elements
-> get(index): no direct access. It starts from first or last, whichever is nearer
   (if index < size/2 starts from first, else starts from last) and walks node by node.

ADVANTAGE:-
-> Add/remove at start and end is very fast (no shifting)
-> No resizing and no copying of the array
-> Can be used as List, Queue, Stack and Deque

DISADVANTAGE:-
-> get(index) is slow because it must walk through nodes (O(n))
-> More memory, because each node stores 2 extra addresses (prev and next)
-> Insert in the middle is also slow to reach the position (O(n)), only the pointer change is fast
-> Not cache friendly, so in real projects ArrayList is mostly faster

NOTE:-
-> Methods that are avaliable in object class,iterable interface,collection interface,list interface,queue,deque,stack - all are works in linkedlist class
*/

package com.corejava.c10_collections.ListInterface;

import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Arrays;

public class LinkedListClass
{
    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        // Use LinkedList reference (not List) to get Deque methods like addFirst(), poll(), push()
        LinkedList<String> list = new LinkedList<String>();
        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- Add element to linkedlist (add()) -----------------
        list.add("Ram");
        list.add("Sita");
        list.add("Arun");
        list.add("Divya");
        list.add("Ram");
        list.add("Kavi");
        System.out.println("Linkedlist elements in list : " + list);

        // ----------------- Add element at given index position (add(index, element)) -----------------
        list.add(2, "Mani");
        System.out.println("Add element at index 2 : " + list);

        // ----------------- Add all elements of another collection (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        list.addAll(extra);
        System.out.println("Add all elements of another collection : " + list);

        // ----------------- Display linkedlist elements using enhanced for loop(one by one) -----------------
        System.out.println("Linkedlist elements display one by one using enhanced for loop : ");
        for(String name : list)
        {
            System.out.println(name);
        }

        // ----------------- Add new element at starting position (addFirst()) -----------------
        list.addFirst("Anu");
        System.out.println("Add new element at starting position : " + list);

        // ----------------- Add new element at ending position (addLast()) -----------------
        list.addLast("Vijay");
        System.out.println("Add new element at ending position : " + list);

        // ----------------- Add element at starting position (offerFirst()) returns true -----------------
        System.out.println("offerFirst() : " + list.offerFirst("Raja"));

        // ----------------- Add element at ending position (offerLast()) returns true -----------------
        System.out.println("offerLast() : " + list.offerLast("Selvi"));

        // ----------------- Add element at ending position as queue (offer()) returns true -----------------
        System.out.println("offer() : " + list.offer("Geetha"));
        System.out.println("List after offer methods : " + list);

        // ----------------- Add element at starting position as stack (push()) -----------------
        list.push("Bala");
        System.out.println("Add element at starting position using push() : " + list);

        // ----------------- Checking whether element present in linkedlist (contains()) -----------------
        System.out.println("Checking whether element present in linkedlist : " + list.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + list.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) -----------------
        System.out.println("Check whether 2 objects are equal : " + list.equals(list1));

        // ----------------- Get element based on index given (get()) -----------------
        System.out.println("Get element based on index given : " + list.get(3));

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + list.getClass());

        // ----------------- Get the first element in linkedlist (getFirst()) -----------------
        System.out.println("Get the first element in linkedlist : " + list.getFirst());

        // ----------------- Get the last element in linkedlist (getLast()) -----------------
        System.out.println("Get the last element in linkedlist : " + list.getLast());

        // ----------------- Get the first element without removing (peek()) returns null if empty -----------------
        System.out.println("peek() : " + list.peek());

        // ----------------- Get the first element without removing (peekFirst()) returns null if empty -----------------
        System.out.println("peekFirst() : " + list.peekFirst());

        // ----------------- Get the last element without removing (peekLast()) returns null if empty -----------------
        System.out.println("peekLast() : " + list.peekLast());

        // ----------------- Get the first element without removing (element()) throws exception if empty -----------------
        System.out.println("element() : " + list.element());

        // ----------------- Find hashcode of linkedlist (hashCode()) -----------------
        System.out.println("Find hashcode of linkedlist : " + list.hashCode());

        // ----------------- Find index position of element in linkedlist (indexOf()) -----------------
        System.out.println("Find index position of element in linkedlist : " + list.indexOf("Arun"));

        // ----------------- Find index pos of last occurrence of given element (lastIndexOf()) -----------------
        System.out.println("Find index pos of last occurrence of given element : " + list.lastIndexOf("Ram"));

        // ----------------- Find number of elements in linkedlist (size()) -----------------
        System.out.println("Find number of elements in linkedlist : " + list.size());

        // ----------------- Check whether linkedlist is empty (isEmpty()) -----------------
        System.out.println("Check whether linkedlist is empty : " + list.isEmpty());

        // ----------------- Replace element at given index (set()) returns old element -----------------
        System.out.println("Replace element at index 1 (old element) : " + list.set(1, "Suresh"));
        System.out.println("List after set() : " + list);

        // ----------------- Get a part of linkedlist (subList()) from index 2 to 5 (5 not included) -----------------
        System.out.println("Get part of linkedlist using subList(2,5) : " + list.subList(2, 5));

        // ----------------- Remove elements at specified index position (remove(index)) -----------------
        System.out.println("Remove elements at specified index position : " + list.remove(3));

        // ----------------- Remove given element (remove(Object)) removes first occurrence, returns true -----------------
        System.out.println("Remove given element : " + list.remove("Hari"));

        // ----------------- Remove first element (remove() without argument) -----------------
        System.out.println("Remove first element using remove() : " + list.remove());

        // ----------------- Remove elements at starting position (removeFirst()) -----------------
        System.out.println("Remove elements at starting position : " + list.removeFirst());

        // ----------------- Remove elements at ending position (removeLast()) -----------------
        System.out.println("Remove elements at ending position : " + list.removeLast());

        // ----------------- Remove first element and return it (poll()) returns null if empty -----------------
        System.out.println("poll() : " + list.poll());

        // ----------------- Remove first element and return it (pollFirst()) -----------------
        System.out.println("pollFirst() : " + list.pollFirst());

        // ----------------- Remove last element and return it (pollLast()) -----------------
        System.out.println("pollLast() : " + list.pollLast());

        // ----------------- Remove first element as stack (pop()) throws exception if empty -----------------
        System.out.println("pop() : " + list.pop());
        System.out.println("List after remove methods : " + list);

        // ----------------- Remove first occurrence of given element (removeFirstOccurrence()) -----------------
        list.addFirst("Ram");
        System.out.println("List before removeFirstOccurrence : " + list);
        System.out.println("removeFirstOccurrence(\"Ram\") : " + list.removeFirstOccurrence("Ram"));

        // ----------------- Remove last occurrence of given element (removeLastOccurrence()) -----------------
        System.out.println("removeLastOccurrence(\"Ram\") : " + list.removeLastOccurrence("Ram"));
        System.out.println("List after removing occurrences : " + list);

        // ----------------- Remove elements by condition (removeIf()) -----------------
        list.add("Ravi");
        list.add("Rani");
        System.out.println("List before removeIf : " + list);
        System.out.println("Remove names starting with R : " + list.removeIf(name -> name.startsWith("R")));
        System.out.println("List after removeIf : " + list);

        // ----------------- Reverse the elements in linkedlist (reversed()) - Java 21+ -----------------
        System.out.println("Reverse the elements in linkedlist : " + list.reversed());

        // ----------------- Iterate in reverse order (descendingIterator()) -----------------
        System.out.println("Iterate in reverse order using descendingIterator() : ");
        Iterator<String> dit = list.descendingIterator();
        while(dit.hasNext())
        {
            System.out.println(dit.next());
        }

        // ----------------- Sort the elements (sort()) null means natural order (A to Z) -----------------
        list.sort(null);
        System.out.println("Sort the elements in A to Z : " + list);

        // ----------------- Convert linkedlist to String (toString()) -----------------
        System.out.println("Convert linkedlist to String : " + list.toString());

        // ----------------- Convert linkedlist to Array (toArray()) -----------------
        Object[] arr = list.toArray();
        System.out.println("Convert linkedlist to Array : " + Arrays.toString(arr));

        // ----------------- Copy linkedlist (clone()) -----------------
        LinkedList<String> copy = new LinkedList<String>();
        copy = (LinkedList<String>)list.clone();
        System.out.println("Copy of linkedlist using clone() : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) -----------------
        copy.removeAll(list1);
        System.out.println("Remove all common elements with list1 : " + copy);

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if list changed -----------------
        System.out.println("Keep only common elements with list1 : " + list.retainAll(list1));
        System.out.println("List after retainAll : " + list);

        // ----------------- Replace all elements with result of expression (replaceAll()) -----------------
        list.replaceAll(name -> name.toUpperCase());
        System.out.println("Replace all elements with result of expression : " + list);

        // ----------------- Iterate elements in linkedlist using iterator() -----------------
        System.out.println("Iterate elements in linkedlist using iterator() : ");
        Iterator<String> it = list.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Iterate elements in linkedlist using listIterator() -----------------
        System.out.println("Iterate elements in linkedlist using listIterator() : ");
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

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        list.forEach(x -> System.out.println(x));

        // ----------------- Clear all elements in linkedlist (clear()) -----------------
        list.clear();
        System.out.println("Clear all elements in linkedlist : " + list);
    }
}
