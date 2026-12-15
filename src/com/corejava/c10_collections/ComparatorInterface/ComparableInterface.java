/*
COllections.sort() not works with class reference becuase that not implements comparabale class but Integer implements comparable so 
now we manuallay implement it to work with sort  
*/
package com.corejava.c10_collections.ComparatorInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

class ClRoom implements Comparable<ClRoom>
{
    int age;
    String name;
    
    public ClRoom(int age, String name) 
    {
        this.age = age;
        this.name = name;
    }

    public String toString() 
    {
        return "ClRoom [age=" + age + ", name=" + name + "]";
    }

    public int compareTo(ClRoom that)
    {
        if(this.age > that.age)
            return 1;
        else
            return -1;
    }
}
public class ComparableInterface
{
    public static void main(String args[])
    {
        List<ClRoom> cl = new ArrayList<ClRoom>();
        cl.add(new ClRoom(21,"Ravi"));
        cl.add(new ClRoom(23,"Ram"));
        cl.add(new ClRoom(22,"Divya"));
        cl.add(new ClRoom(20,"Hari"));

        Collections.sort(cl);
        
        for(ClRoom c : cl)
            System.out.println(c);
    }
}