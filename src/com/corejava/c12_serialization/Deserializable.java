package com.corejava.c12_serialization;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserializable 
{
    public static void main(String args[]) throws IOException,ClassNotFoundException
    {
        File file = new File("/home/divya/Documents/CORE_JAVA/Serializable/Notebook.txt");

                ObjectInputStream input = new ObjectInputStream(new FileInputStream(file));
                Notebook book = (Notebook) input.readObject();
                input.close();
                System.out.println("Name : " + book.getName() + "," + "Age : " + book.getAge() + "," + "Id :" + book.getId());
    }
}
