/*
 EXTERNALIZABLE COMPLETE EXAMPLE
 -------------------------------
 • Externalizable Interface
 • writeExternal()
 • readExternal()
 • Custom Serialization
 • Custom Deserialization
 • Saving object to file
 • Reading object from file
 */
package com.corejava.c12_serialization;

import java.io.*;

class Employee implements Externalizable
{
    private int id;
    private String name;
    private double salary;

    // Mandatory No-Argument Constructor
    public Employee()
    {
        System.out.println("Default Constructor Called");
    }

    public Employee(int id, String name, double salary)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    /* Custom Serialization Decide what to save */
    public void writeExternal(ObjectOutput out) throws IOException
    {
        System.out.println("writeExternal() Called");

        out.writeInt(id);
        out.writeObject(name);
        // salary intentionally NOT saved
    }

    /*  Custom Deserialization Read data in same order as written */
    public void readExternal(ObjectInput in)  throws IOException, ClassNotFoundException
    {
        System.out.println("readExternal() Called");

        id = in.readInt();
        name = (String) in.readObject();
        // salary was never stored
        salary = 0.0;
    }

    public String toString()
    {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}

public class ExternalizableInterface
{
    public static void main(String[] args)
    {
        Employee emp = new Employee(101,"Divya",100000);
        System.out.println("Before Serialization:");
        System.out.println(emp);

        // ================= Serialization =================
        try
        {
            FileOutputStream fos =  new FileOutputStream("/home/divya/Documents/CORE_JAVA/Serializable/Employee.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(emp);
            oos.close();
            fos.close();
            System.out.println( "\nObject Serialized Successfully" );
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        // ================= Deserialization =================
        try
        {
            FileInputStream fis = new FileInputStream("/home/divya/Documents/CORE_JAVA/Serializable/Employee.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Employee restoredEmp = (Employee) ois.readObject();
            ois.close();
            fis.close();
            System.out.println( "\nAfter Deserialization:");
            System.out.println(restoredEmp);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}