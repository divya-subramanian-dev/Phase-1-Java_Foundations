/* 
 SERIALIZATION
 -------------
 Serialization is the process of converting an object
 into a byte stream so that it can be:
 • Saved into a file
 • Sent through a network
 • Stored in a database/cache
 OBJECT
 Employee e = new Employee(101, "Divya");
          |
          v
 Serialization
          |
          v
 Byte Stream

 DESERIALIZATION
 ---------------
 Deserialization is the process of converting
 a byte stream back into an object.
 Byte Stream
          |
          v
 Deserialization
          |
          v
 Employee Object

 HOW TO MAKE A CLASS SERIALIZABLE?
 ---------------------------------
 Implement Serializable interface.
 Example:
 import java.io.Serializable;
 class Employee implements Serializable
 {
     private int id;
     private String name;
 }
 Serializable is a MARKER INTERFACE.
 Marker Interface:
 • Interface with no methods
 Examples:
 • Serializable
 • Cloneable
 • RandomAccess

 SERIALIZATION EXAMPLE
 ---------------------
 FileOutputStream fos = new FileOutputStream("emp.ser");
 ObjectOutputStream oos = new ObjectOutputStream(fos);
 oos.writeObject(emp);

 DESERIALIZATION EXAMPLE
 -----------------------
 FileInputStream fis = new FileInputStream("emp.ser");
 ObjectInputStream ois = new ObjectInputStream(fis);
 Employee emp =(Employee)ois.readObject();

 serialVersionUID
 ----------------
 Used to verify that sender and receiver have compatible versions of the class.
 Example:
 private static final long
 serialVersionUID = 1L;

 transient KEYWORD
 -----------------
 transient fields are NOT serialized.-> if mention transisent in any field that value not convert to byte instead it write default value null or 0
 Example:
 class Employee implements Serializable
 {
     private int id;
     transient String password;
 }
 password will not be stored in the byte stream.

 static VARIABLES
 ----------------
 static variables belong to the class, not to the object.
 Therefore static variables are NOT serialized.

 SERIALIZABLE vs EXTERNALIZABLE
 ------------------------------
 Serializable
 • Default serialization
 • Easy to use

 Externalizable
 • Custom serialization
 • More control
 • Faster in some cases

 REAL-TIME USE CASES
 -------------------
 • File storage
 • Distributed systems
 • Network communication
 • Session replication
 • Caching framework
*/
package com.corejava.c12_serialization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializableInterface
{
    public static void main(String args[]) throws IOException
    {
        Notebook book = new Notebook();
        book.setName("Divya");
        book.setAge(22);
        book.setId(12735);

        File file = new File("/home/divya/Documents/CORE_JAVA/Serializable/Notebook.txt");
        if(!file.exists())
        {
            if(file.createNewFile())
            {
                ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file));
                output.writeObject(book);
                output.close();
                System.out.println("Data Transfer is Successful");
            }
        }
    }
}
