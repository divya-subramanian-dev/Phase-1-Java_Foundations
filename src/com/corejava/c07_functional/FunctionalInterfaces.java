/* 
FUNCTIONAL INTERFACE
-> When interface have only one method(public abstract by default)
-> for interface not able to create object so extend interface with class then call it or else use anonymous class
-> @FunctionalInterface using this annotation make sure only one method present in this interface
*/
package com.corejava.c07_functional;

@FunctionalInterface // - this make sure only one method present in this interface
interface funcA
{
    void show();
}
// class funcB implements funcA
// {
//     public void show()
//     {
//         System.out.println("In show");
//     }
// }
public class FunctionalInterfaces 
{
    public static void main(String args[])
    {
        funcA obj = new funcA()
        {
            public void show()
            {
                System.out.println("In show");
            }
        };
        obj.show();
    }
}
