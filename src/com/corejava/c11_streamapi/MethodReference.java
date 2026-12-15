package com.corejava.c11_streamapi;
import java.util.Arrays;
import java.util.List;

public class MethodReference {
    public static void main(String args[])
    {
        List<String> name = Arrays.asList("Divya" , "Harini" , "MuthuLakshmi" , "Subramanian" , "Ezhilko");

        System.out.println("Normal Stream:");
        List<String> names = name.stream()
                      .map(n -> n.toUpperCase())
                      .toList();
        System.out.println(names);      

        System.out.println("Method reference:");
        List<String> names1 = name.stream()
                      .map(String::toUpperCase) //mention (class method comes from)::methodname
                      .toList();
        names1.forEach(System.out::println);  
    }
}
