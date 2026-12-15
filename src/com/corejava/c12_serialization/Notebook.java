package com.corejava.c12_serialization;
import java.io.Serializable;
public class Notebook implements Serializable
{
    private String name;
    private transient int age;
    private int id;

    public String getName() 
    {
        return name;
    }
    public void setName(String name) 
    {
        this.name = name;
    }
    public int getAge() 
    {
        return age;
    }
    public void setAge(int age) 
    {
        this.age = age;
    }
    public int getId() 
    {
        return id;
    }
    public void setId(int id) 
    {
        this.id = id;
    }
}