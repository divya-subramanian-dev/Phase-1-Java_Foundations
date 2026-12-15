package com.corejava.c10_collections.ComparatorInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

class LabRoom
{
    int age;
    String name;
    
    public LabRoom(int age, String name) 
    {
        this.age = age;
        this.name = name;
    }

    public String toString() 
    {
        return "LabRoom [age=" + age + ", name=" + name + "]";
    }
}
public class ComparatorInterface2
{
    public static void main(String args[])
    {
        Comparator<LabRoom> com = new Comparator<LabRoom>() 
        {
            public int compare(LabRoom i ,LabRoom j )
            {
                if(i.age > j.age)
                    return 1;
                else
                    return -1;

            }
        };
        List<LabRoom> lab = new ArrayList<LabRoom>();
        lab.add(new LabRoom(21,"Ravi"));
        lab.add(new LabRoom(23,"Ram"));
        lab.add(new LabRoom(22,"Divya"));
        lab.add(new LabRoom(20,"Hari"));

        Collections.sort(lab,com);
        
        for(LabRoom l : lab)
            System.out.println(l);
    }
}