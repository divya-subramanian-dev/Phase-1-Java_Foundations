/*
ARRAYLIST:-
-> It store any number of data not fixed size
-> It store as list within square bracket [2,3,4,5]
-> Arraylist class extends List interface and List interface extends Collection interface 
-> We can create object of arraylist with collection interface
   ex: Collection list = new ArrayList(); 
   ex: List list = new ArrayList(); -but list interface have lot of methods to use so prefer to create object of list
-> Mention the datatype of elements while creating object is prefered , if not mentioned then data treated as object type
   ex: Collection<Integer> list = new ArrayList<Integer>();
-> Must want to import all interface and classes that we used in code
-> Arraylist class have lot of methods to do operations such as adding element(add()) , remove(),addfirst(),addlat(),get() index ,indexof().toArray() etc
-> We can directly print arraylist object - it display as list of elements , no need to use for loop like using for Array
   ex: System.out.println(list);
-> it allow duplicate elements 
-> it follows inserted order of elements in arraylist

INTERNAL STORAGE:-
-> An ArrayList stores data in a normal array inside. Capacity means the size of that inside array. Size means how many elements you actually added.
    EX:List<String> list = new ArrayList<>();
    At this point, the inside array is empty (length 0). No space is reserved yet. This saves memory if you never add anything.
    list.add("A");
    now, on the first add, Java creates an array of 10 slots:
    Index:  0    1    2    3    4    5    6    7    8    9
           [ A ][ - ][ - ][ - ][ - ][ - ][ - ][ - ][ - ][ - ]
    Capacity = 10
    Size = 1
    You can add 9 more elements without any extra work.
-> When 10 capacity is full 
        Calculate new capacity: 10 + (10 / 2) = 15
        Create a new array of length 15
        Copy all 10 old elements into the new array
        Add the new element 11
        The old array is thrown away (garbage collected)
-> Next growth: 15 becomes 22, then 22 becomes 33, and so on.

DISADVANTAGE:-
-> Insert in the middle position of arraylist shifts all elements after it. it takes more time

NOTE:-
-> Methods that are avaliable in object class,iterable interface,collection interface,list interface - all are works in linkedlist class
*/

package com.corejava.c10_collections.ListInterface;

import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;

public class ArrayListClass
{
    public static void main(String args[])
    {
        List<Integer> list = new ArrayList<Integer>();
        List<Integer> list1 = new LinkedList<Integer>();
        list1.add(10);
        list1.add(100);
        list1.add(20);
        list1.add(70);
        list1.add(10);

        // ----------------- Add element to arrylist (add()) -----------------
        list.add(10);
        list.add(100);
        list.add(20);
        list.add(70);
        list.add(10);
        list.add(23);
        System.out.println("Arraylist elements in list : " + list);

        // ----------------- Display arraylist elements usinf enhanced for loop(one by one) -----------------
        System.out.println("Arraylist elements display one by one using enhanced for loop : ");
        for(int num : list)
        {
            System.out.println(num);
        }

        // ----------------- Add new element at starting position (addFirst()) -----------------
        list.addFirst(35);
        System.out.println("Add new element at starting position : " + list );
        
        // ----------------- Add new element at endining position (addLast()) -----------------
        list.addLast(357);
        System.out.println("Add new element at ending position : " + list );

        // ----------------- Checking whether element present in arralist (contains()) -----------------
        System.out.println("Checking whether element present in arralist : " + list.contains(60));

        // ----------------- Check whether 2 objects are equal (equal()) -----------------
        System.out.println("Check whether 2 objects are equal: " + list.equals(list1));

        // ----------------- Get element based on index given (get()) -----------------
        System.out.println("Get element based on index given: " +  list.get(3));

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + list.getClass());

        // ----------------- Get the 1st index position element in arraylist (getFirst()) -----------------
        System.out.println("Get the 1st index position element in arraylist : " + list.getFirst());

        // ----------------- Get the last index position element in arraylist (getLast()) -----------------
        System.out.println("Get the last index position element in arraylist : " + list.getLast());

        // ----------------- Find hashcode of element in arraylist (hashcode()) -----------------
        System.out.println("Find hashcode of element in arraylist : " + list.hashCode());

        // ----------------- Find index position of element in arraylist (indexOf()) -----------------
        System.out.println("Find index position of element in arraylist : " + list.indexOf(20));

        // ----------------- Find index pos of last occureence of given element (lastindexOf()) -----------------
        System.out.println("Find index pos of last occureence of given element : " + list.lastIndexOf(10));

        // ----------------- Find number of elements in arraylist (size()) -----------------
        System.out.println("Find number of elements in arraylist : " + list.size());

        // ----------------- Check whether arraylist is empty (isEmpty()) -----------------
        System.out.println("Check whether arraylist is empty : " + list.isEmpty());

        // ----------------- Remove elements at specified index position (remove()) -----------------
        System.out.println("Remove elements at specified index position : " + list.remove(3));

        // ----------------- Remove elements at starting index position (removeFirst()) -----------------
        System.out.println("Remove elements at starting index position : " + list.removeFirst());

        // ----------------- Remove elements at endining index position (removeLast()) -----------------
        System.out.println("Remove elements at endining index position : " + list.removeLast());

        // ----------------- Reverse the elements in arraylist (reversed()) -----------------
        System.out.println("Reverse the elements in arraylist : " + list.reversed());

        // ----------------- Convert arraylist to String (toString()) -----------------
        System.out.println("Convert arraylist to String : " + list.toString());

        // ----------------- Convert arraylist to Array (toArray()) -----------------
        System.out.println("Convert arraylist to Array : " + list.toArray());

        // ----------------- Return true when have remaining elements after remove common elements in both collection (retailAll()) -----------------
        System.out.println("Return true when have remaining elements after remove common elements in both collection: " + list.retainAll(list1));

        // ----------------- Replace all elements with result of expression (replaceAll()) -----------------
        list.replaceAll(y -> y*2);
        System.out.println("Replace all elements with result of expression:" + list);

        // ----------------- Iterate elements in arraylist using iterator()-----------------
        System.out.println("Iterate elements in arraylist using iterator() : ");
        Iterator<Integer> it = list.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Iterate elements in arraylist using listiterator()-----------------
        System.out.println("Iterate elements in arraylist using listiterator() : ");
        ListIterator<Integer> it1 = list.listIterator();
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

        // ----------------- Display elements using foreach method-----------------
        System.out.println("Display elements using foreach method : ");
        list.forEach(x -> System.out.println(x));

        // ----------------- clear all elements in arraylist-----------------
        list.clear();
        System.out.println("clear all elements in arraylist : " + list);
    }
}
