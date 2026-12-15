package com.corejava.c11_streamapi;

import java.util.*;

class Family
{
    private String name;
    private int age;
    
    public Family() {
    }

    public Family(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
public class ConstructorReference {
    public static void main(String args[])
    {
        List<String> name = Arrays.asList("Divya" , "Harini" , "MuthuLakshmi" , "Subramanian" , "Ezhilko");

        List<Family> fams = new ArrayList<>();

        System.out.println("Normal for loop to add objecs to list:");
        for(int i=0;i<name.size();i++)
        {
            fams.add(new Family());
        }
        System.out.println(fams);

        System.out.println("Constructor Reference to add objecs to list:");
        fams = name.stream()
                   .map(Family::new) // which class operator depends on::what operator to use
                   .toList();
        System.out.println(fams);
    }
}
