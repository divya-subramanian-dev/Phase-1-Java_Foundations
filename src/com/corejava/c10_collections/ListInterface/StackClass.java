/*
STACK:-
-> Stack stores data in LIFO order (Last In First Out). The element added last is removed first
   Real life example: pile of plates. We put a plate on top and take the plate from the top
-> It prints as a list within square brackets [2,3,4,5]. The LAST element in the print is the TOP of the stack
-> Stack class extends Vector class. Vector extends AbstractList and implements List, RandomAccess, Cloneable, Serializable
   So all Vector and List methods also work in Stack
-> It is a legacy class (from Java 1.0), same as Vector
-> We create the object with Stack reference. (List reference will hide push(), pop(), peek())
   ex: Stack<Integer> stack = new Stack<>();   -> Stack methods + Vector methods + List methods
   ex: List<Integer> stack = new Stack<>();    -> only List methods (not useful)
-> Mention the datatype while creating the object (generics), otherwise data is treated as Object type
   ex: Stack<String> stack = new Stack<String>();
-> Must import java.util.Stack (and other classes we use)
-> Stack has only 1 constructor:
   Stack()   -> creates an empty stack (capacity 10, from Vector)
-> Stack has 5 own methods:
   push(e)       -> adds element on the top, returns that element
   pop()         -> removes the top element and returns it. Throws EmptyStackException if stack is empty
   peek()        -> returns the top element without removing. Throws EmptyStackException if stack is empty
   empty()       -> returns true if stack has no elements
   search(e)     -> returns position of element from the TOP (top = 1). Returns -1 if not found
-> Other methods come from Vector: add(), get(), remove(), size(), contains(), indexOf(), isEmpty(), clear(), firstElement(), lastElement() etc.
-> We can directly print the object: System.out.println(stack);
-> It allows duplicate elements
-> It allows null elements
-> It follows insertion order when printing or iterating (bottom to top)
-> It is THREAD-SAFE (synchronized), because all methods come from Vector

INTERNAL STORAGE:-
-> Stack stores data in a normal array inside (same as Vector). The TOP of the stack is the LAST position of the array
-> Array of 10 slots is created immediately when we create the object (capacity = 10, size = 0)
   EX: Stack<String> stack = new Stack<>();
   stack.push("A");
   stack.push("B");
   stack.push("C");

   Index:  0    1    2    3    4   ...
          [ A ][ B ][ C ][ - ][ - ]
                       ^ top

-> push("D"): puts D at the next free position (end of the array). Very fast
   Index:  0    1    2    3    4   ...
          [ A ][ B ][ C ][ D ][ - ]
                            ^ top

-> pop(): takes the last element (D), removes it, and returns it. No shifting, so it is fast
   Index:  0    1    2    3    4   ...
          [ A ][ B ][ C ][ - ][ - ]
                       ^ top

-> peek(): only looks at the last element (C). Nothing is removed
-> search("C"): counts from the top. C = 1, B = 2, A = 3. If not found it gives -1
-> When 10 capacity is full, it doubles the capacity (10 -> 20 -> 40 ...), same as Vector
-> Every method is synchronized, so each method takes a lock and releases it. This is the reason Stack is slower than ArrayDeque

OPERATIONS (time):-
-> push()   -> O(1) (amortized)
-> pop()    -> O(1)
-> peek()   -> O(1)
-> search() -> O(n), it checks element by element from the top

ITERATION:-
-> for-each loop, iterator(), listIterator(), forEach(), Enumeration (elements()) all work
-> They go from BOTTOM to TOP (insertion order), which is NOT the order of pop()
   EX: push A, B, C -> loop prints A, B, C but pop() gives C, B, A

REAL TIME USES:-
-> Undo / Redo in editors
-> Browser back button (history)
-> Checking balanced brackets ( { [ ] } )
-> Expression evaluation and conversion (infix to postfix)
-> Method calls in JVM (call stack)
-> Depth First Search (DFS)
-> Reverse a string or a list

ADVANTAGE:-
-> Very easy to use for LIFO work (push, pop, peek)
-> Push, pop, peek are fast, O(1)
-> Not fixed size, grows automatically
-> Thread-safe

DISADVANTAGE:-
-> Slower than ArrayDeque because of synchronization (even in single thread programs)
-> Legacy class, so not preferred in new projects
-> Because it extends Vector, we can break the LIFO rule using methods like add(index, e), get(index), remove(index)
   EX: stack.add(0, "X") inserts at the bottom, which is not how a stack should work
-> Doubling the capacity can waste memory
-> search() is slow for big stacks (O(n))

NOTE:-
-> In new projects use Deque with ArrayDeque for single thread (recommended by Java documentation)
   ex: Deque<Integer> stack = new ArrayDeque<>();
       stack.push(10);  stack.pop();  stack.peek();
-> ArrayDeque: push() adds at the FRONT and printing shows the top first. Stack: push() adds at the END and printing shows the top last
-> ArrayDeque does not allow null. Stack allows null
-> For multi thread use ConcurrentLinkedDeque or LinkedBlockingDeque
*/

package com.corejava.c10_collections.ListInterface;

import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Stack;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Enumeration;
import java.util.Arrays;

public class StackClass
{
    @SuppressWarnings("unchecked")
    public static void main(String args[])
    {
        // ----------------- Stack constructor -----------------
        // Stack has only 1 constructor -> Stack(). It comes with capacity 10 from Vector
        // Stack(Collection c) and Stack(int capacity) are NOT available (unlike Vector)
        // Use Stack reference (not List) to get push(), pop(), peek(), empty(), search()
        Stack<String> stack = new Stack<String>();
        System.out.println("Stack() -> capacity : " + stack.capacity() + ", size : " + stack.size());

        List<String> list1 = new ArrayList<String>();
        list1.add("Ram");
        list1.add("Sita");
        list1.add("Arun");

        // ----------------- Add element on the top of stack (push()) returns the pushed element -----------------
        System.out.println("push() returns the element : " + stack.push("Ram"));
        stack.push("Sita");
        stack.push("Arun");
        stack.push("Divya");
        stack.push("Ram");
        stack.push("Kavi");
        System.out.println("Stack elements (last one is top) : " + stack);

        // ----------------- Add element at given index position (add(index, element)) breaks LIFO rule, use carefully -----------------
        stack.add(2, "Mani"); // vector class method
        System.out.println("Add element at index 2 : " + stack);

        // ----------------- Add all elements of another collection (addAll()) -----------------
        List<String> extra = new ArrayList<String>();
        extra.add("Priya");
        extra.add("Hari");
        stack.addAll(extra);
        System.out.println("Add all elements of another collection : " + stack);

        // ----------------- Add all elements of another collection from given index (addAll(index, collection)) -----------------
        List<String> more = new ArrayList<String>();
        more.add("Meena");
        more.add("Kumar");
        stack.addAll(1, more);
        System.out.println("Add all elements from index 1 : " + stack);
        System.out.println("Size : " + stack.size() + ", Capacity : " + stack.capacity());   // 11 elements, capacity doubled 10 -> 20

        // ----------------- Add element at ending position (addElement()) legacy method, same as push() but returns nothing -----------------
        stack.addElement("Vijay");
        System.out.println("Add element using addElement() : " + stack);

        // ----------------- Add element at given index (insertElementAt(element, index)) legacy method -----------------
        stack.insertElementAt("Anu", 0);
        System.out.println("Add element at index 0 using insertElementAt() : " + stack);

        // ----------------- Add new element at starting position (addFirst()) - Java 21+ (goes to bottom of stack) -----------------
        stack.addFirst("Raja");
        System.out.println("Add new element at starting position : " + stack);

        // ----------------- Add new element at ending position (addLast()) - Java 21+ (goes to top of stack) -----------------
        stack.addLast("Selvi");
        System.out.println("Add new element at ending position : " + stack);

        // ----------------- Display stack elements using enhanced for loop(one by one) bottom to top -----------------
        System.out.println("Stack elements display one by one using enhanced for loop : ");
        for(String name : stack)
        {
            System.out.println(name);
        }

        // ----------------- Get the top element without removing (peek()) throws EmptyStackException if stack is empty -----------------
        System.out.println("Get the top element without removing using peek() : " + stack.peek());

        // ----------------- Check whether stack is empty (empty()) Stack own method -----------------
        System.out.println("Check whether stack is empty using empty() : " + stack.empty());

        // ----------------- Find position of element from the top (search()) top = 1, returns -1 if not found -----------------
        System.out.println("Position of Selvi from top (top element) : " + stack.search("Selvi"));
        System.out.println("Position of Ram from top (nearest to top) : " + stack.search("Ram"));
        System.out.println("Position of Zzz from top (not present) : " + stack.search("Zzz"));

        // ----------------- Checking whether element present in stack (contains()) -----------------
        System.out.println("Checking whether element present in stack : " + stack.contains("Divya"));

        // ----------------- Checking whether all elements of other collection present (containsAll()) -----------------
        System.out.println("Checking whether all elements of other collection present : " + stack.containsAll(list1));

        // ----------------- Check whether 2 objects are equal (equals()) -----------------
        System.out.println("Check whether 2 objects are equal : " + stack.equals(list1));

        // ----------------- Get element based on index given (get()) index 0 is the bottom of stack -----------------
        System.out.println("Get element based on index given : " + stack.get(3));

        // ----------------- Get element based on index given (elementAt()) legacy method -----------------
        System.out.println("Get element based on index using elementAt() : " + stack.elementAt(4));

        // ----------------- Find which class depends on (getClass()) -----------------
        System.out.println("Find which class depends on : " + stack.getClass());

        // ----------------- Get the first element (bottom) in stack (firstElement()) legacy method -----------------
        System.out.println("Get the bottom element using firstElement() : " + stack.firstElement());

        // ----------------- Get the last element (top) in stack (lastElement()) legacy method, same as peek() -----------------
        System.out.println("Get the top element using lastElement() : " + stack.lastElement());

        // ----------------- Get the first element in stack (getFirst()) - Java 21+ -----------------
        System.out.println("Get the first element in stack : " + stack.getFirst());

        // ----------------- Get the last element in stack (getLast()) - Java 21+ -----------------
        System.out.println("Get the last element in stack : " + stack.getLast());

        // ----------------- Find hashcode of stack (hashCode()) -----------------
        System.out.println("Find hashcode of stack : " + stack.hashCode());

        // ----------------- Find index position of element in stack (indexOf()) -----------------
        System.out.println("Find index position of element in stack : " + stack.indexOf("Arun"));

        // ----------------- Find index position of element searching from given index (indexOf(element, index)) -----------------
        System.out.println("Find index of Ram searching from index 3 : " + stack.indexOf("Ram", 3));

        // ----------------- Find index pos of last occurrence of given element (lastIndexOf()) -----------------
        System.out.println("Find index pos of last occurrence of given element : " + stack.lastIndexOf("Ram"));

        // ----------------- Find index of last occurrence searching backward from given index (lastIndexOf(element, index)) -----------------
        System.out.println("Find last index of Ram searching backward from index 8 : " + stack.lastIndexOf("Ram", 8));

        // ----------------- Find number of elements in stack (size()) -----------------
        System.out.println("Find number of elements in stack : " + stack.size());

        // ----------------- Find capacity (size of inside array) of stack (capacity()) -----------------
        System.out.println("Find capacity of stack : " + stack.capacity());

        // ----------------- Check whether stack is empty (isEmpty()) -----------------
        System.out.println("Check whether stack is empty using isEmpty() : " + stack.isEmpty());

        // ----------------- Replace element at given index (set()) returns old element -----------------
        System.out.println("Replace element at index 1 (old element) : " + stack.set(1, "Suresh"));

        // ----------------- Replace element at given index (setElementAt(element, index)) legacy method, returns nothing -----------------
        stack.setElementAt("Bala", 0);
        System.out.println("Stack after set() and setElementAt() : " + stack);

        // ----------------- Get a part of stack (subList()) from index 2 to 5 (5 not included) -----------------
        System.out.println("Get part of stack using subList(2,5) : " + stack.subList(2, 5));

        // ----------------- Remove elements at specified index position (remove(index)) -----------------
        System.out.println("Remove elements at specified index position : " + stack.remove(3));

        // ----------------- Remove given element (remove(Object)) removes first occurrence, returns true -----------------
        System.out.println("Remove given element : " + stack.remove("Hari"));

        // ----------------- Remove given element (removeElement()) legacy method, returns true -----------------
        System.out.println("Remove given element using removeElement() : " + stack.removeElement("Kumar"));

        // ----------------- Remove element at given index (removeElementAt()) legacy method, returns nothing -----------------
        stack.removeElementAt(0);
        System.out.println("Stack after removeElementAt(0) : " + stack);

        // ----------------- Remove elements at starting position (removeFirst()) - Java 21+ (removes bottom element) -----------------
        System.out.println("Remove elements at starting position : " + stack.removeFirst());

        // ----------------- Remove elements at ending position (removeLast()) - Java 21+ (removes top element) -----------------
        System.out.println("Remove elements at ending position : " + stack.removeLast());
        System.out.println("Stack after remove methods : " + stack);

        // ----------------- Remove the top element and return it (pop()) throws EmptyStackException if stack is empty -----------------
        System.out.println("Remove the top element using pop() : " + stack.pop());
        System.out.println("Stack after pop() : " + stack);

        // ----------------- Remove elements by condition (removeIf()) -----------------
        System.out.println("Remove names starting with K : " + stack.removeIf(name -> name.startsWith("K")));
        System.out.println("Stack after removeIf : " + stack);

        // ----------------- Reverse the elements in stack (reversed()) - Java 21+ -----------------
        System.out.println("Reverse the elements in stack : " + stack.reversed());

        // ----------------- Sort the elements (sort()) null means natural order (A to Z) -----------------
        stack.sort(null);
        System.out.println("Sort the elements in A to Z : " + stack);

        // ----------------- Convert stack to String (toString()) -----------------
        System.out.println("Convert stack to String : " + stack.toString());

        // ----------------- Convert stack to Array (toArray()) -----------------
        Object[] arr = stack.toArray();
        System.out.println("Convert stack to Array : " + Arrays.toString(arr));

        // ----------------- Convert stack to String Array (toArray(new String[0])) -----------------
        String[] strArr = stack.toArray(new String[0]);
        System.out.println("Convert stack to String Array : " + Arrays.toString(strArr));

        // ----------------- Copy elements of stack into given array (copyInto()) legacy method -----------------
        String[] copyArr = new String[stack.size()];
        stack.copyInto(copyArr);
        System.out.println("Copy elements into array using copyInto() : " + Arrays.toString(copyArr));

        // ----------------- Copy stack (clone()) -----------------
        Stack<String> copy = (Stack<String>)stack.clone();
        System.out.println("Copy of stack using clone() : " + copy);

        // ----------------- Remove all elements which are present in other collection (removeAll()) -----------------
        copy.removeAll(list1);
        System.out.println("Remove all common elements with list1 : " + copy);

        // ----------------- Display elements using stream -----------------
        // stream() only starts the pipeline. filter() picks matching elements, forEach() gives the final output. Original stack is not changed
        System.out.println("Names starting with R using stream() : ");
        stack.stream().filter(n -> n.startsWith("R")).forEach(System.out::println);

        // ----------------- Increase capacity (ensureCapacity()) -----------------
        stack.ensureCapacity(50);
        System.out.println("Capacity after ensureCapacity(50) : " + stack.capacity());

        // ----------------- Reduce capacity to current size (trimToSize()) -----------------
        stack.trimToSize();
        System.out.println("Capacity after trimToSize() : " + stack.capacity() + ", size : " + stack.size());

        // ----------------- Change size of stack (setSize()) bigger size adds null, smaller size removes extra elements -----------------
        // Stack has no Collection constructor, so create empty stack and use addAll()
        Stack<String> temp = new Stack<String>();
        temp.addAll(stack);
        temp.setSize(10);
        System.out.println("setSize(10) adds null : " + temp);
        temp.setSize(3);
        System.out.println("setSize(3) removes extra elements : " + temp);

        // ----------------- Keep only common elements in both collection (retainAll()) returns true if stack changed -----------------
        System.out.println("Keep only common elements with list1 : " + stack.retainAll(list1));
        System.out.println("Stack after retainAll : " + stack);

        // ----------------- Replace all elements with result of expression (replaceAll()) -----------------
        stack.replaceAll(name -> name.toUpperCase());
        System.out.println("Replace all elements with result of expression : " + stack);

        // ----------------- Iterate elements in stack using iterator() bottom to top -----------------
        System.out.println("Iterate elements in stack using iterator() : ");
        Iterator<String> it = stack.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // ----------------- Iterate elements in stack using listIterator() -----------------
        System.out.println("Iterate elements in stack using listIterator() : ");
        ListIterator<String> it1 = stack.listIterator();
        System.out.println("Move forward (bottom to top) :");
        while(it1.hasNext())
        {
            System.out.println(it1.next());
        }
        System.out.println("Move backward (top to bottom) :");
        while(it1.hasPrevious())
        {
            System.out.println(it1.previous());
        }

        // ----------------- Iterate elements in stack using Enumeration (elements()) legacy way -----------------
        System.out.println("Iterate elements in stack using Enumeration : ");
        Enumeration<String> en = stack.elements();
        while(en.hasMoreElements())
        {
            System.out.println(en.nextElement());
        }

        // ----------------- Display elements using forEach method -----------------
        System.out.println("Display elements using forEach method : ");
        stack.forEach(x -> System.out.println(x));

        // ----------------- Real LIFO usage: pop() all elements one by one until stack is empty -----------------
        Stack<String> s2 = new Stack<String>();
        s2.push("A");
        s2.push("B");
        s2.push("C");
        System.out.println("New stack s2 : " + s2);
        System.out.println("Pop elements one by one (reverse order of push) : ");
        while(!s2.empty())
        {
            System.out.println(s2.pop());
        }

        // ----------------- EmptyStackException when pop() or peek() on empty stack -----------------
        try
        {
            s2.pop();
        }
        catch(EmptyStackException e)
        {
            System.out.println("pop() on empty stack gives : " + e);
        }

        try
        {
            s2.peek();
        }
        catch(EmptyStackException e)
        {
            System.out.println("peek() on empty stack gives : " + e);
        }

        // ----------------- Remove all elements in stack (removeAllElements()) legacy method -----------------
        copy.removeAllElements();
        System.out.println("Remove all elements using removeAllElements() : " + copy);

        // ----------------- Clear all elements in stack (clear()) -----------------
        stack.clear();
        System.out.println("Clear all elements in stack : " + stack);
    }
}
