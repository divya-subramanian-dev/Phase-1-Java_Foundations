package com.corejava.c11_streamapi;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClass 
{
    public static void main(String args[])
    {
        List<String> names = Arrays.asList("Divya" , "Harini" , "MuthuLakshmi" , "Subramanian" , "Ezhilko");

        //INcase "k" not present in any names then it shows nullpointer exception to avoid that use optionalclass
        Optional<String> name = names.stream()
                      .filter(n -> n.contains("k"))
                      .findFirst();
        System.out.println(name);
        //INcase "x" not present in any names then it shows nullpointer exception to avoid that use optionalclass
        Optional<String> name1 = names.stream()
                      .filter(n -> n.contains("x"))
                      .findFirst();
        System.out.println(name1.orElse("Not Found"));
        //INcase "x" not present in any names then it shows nullpointer exception to avoid that use optionalclass
        Optional<String> name2 = names.stream()
                      .filter(n -> n.contains("x"))
                      .findFirst();
        System.out.println(name2);
          //INcase "x" not present in any names then it shows nullpointer exception to avoid that use optionalclass
        String name3 = names.stream()
                      .filter(n -> n.contains("x"))
                      .findFirst()
                      .orElse("Not Found");
        System.out.println(name3);      
    }
}