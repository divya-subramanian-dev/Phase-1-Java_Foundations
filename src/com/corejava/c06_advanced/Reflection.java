// Reflection is the mirror of class so if we create class ,by using refelction we can access and execute fields and methods 
package com.corejava.c06_advanced;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
class Colors
{
    private String pen;
    private String note;
    private String dept = "sales";
    
    public String getPen() 
    {
        return pen;
    }
    public void setPen(String pen) 
    {
        this.pen = pen;
    }
    public String getNote() 
    {
        return note;
    }
    public void setNote(String note) 
    {
        this.note = note;
    }
    public String getDept()
    {
        return dept;
    }
    public void getColor()
    {
        System.out.println("Color of fields");
    }
}
public class Reflection 
{
    static String noteName;
    static String notedept;

    //In Runtime set the value using reflection (current add value infuture also possible to add by others)
    public void setValue(Object targetObj, String fieldInput, String Value) throws Exception
    {
        Field field = targetObj.getClass().getDeclaredField(fieldInput);
        field.setAccessible(false);
        field.set(targetObj,Value);
    }
    public static void main(String args[]) throws Exception
    {
        Colors co = new Colors();

        System.out.println("Access the fields of class using reflection");
        Field[] fieldList = co.getClass().getDeclaredFields();
        for(Field field :fieldList)
        {
            System.out.println(field.getName());
        }
 
        System.out.println("Access the methods of class using reflection");
        Method[] methodList = co.getClass().getDeclaredMethods();
        for(Method method : methodList)
        {
            System.out.println(method.getName());
        }
        System.out.println("Execute the method using reflection");
        for(Method method : methodList)
        {
           if(method.getName().equals("getColor"))
           {
              method.invoke(co);
           }
        }

        System.out.println("Change the private field value using reflection");
        System.out.println("Before reflection dept name  : " + co.getDept());
        for(Field field :fieldList)
        {
            if(field.getName().equals("dept"))
            {
                field.setAccessible(true);
                field.set(co, "HR");
            }
        }
        System.out.println("After reflection dept name  : " + co.getDept());

        Reflection handler = new Reflection();
        handler.setValue(handler,"noteName" , "se");
        handler.setValue(handler,"notedept", "hr");
        System.out.println("After reflection set value at runtime : " + noteName);
        System.out.println("After reflection set value at runtime : " + notedept);
    }
}
