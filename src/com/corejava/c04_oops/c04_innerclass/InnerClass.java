/* 
INNER CLASS:- - class inside class
if create inner class we create a 
object of outer class - only allow to acess that class variables and methods only
object for inner class :
- if create object for inner class shows error like B class not found vecause that present inside A class so
- create object like A.B obj1 = obj.new B();
Object for static inner class:
- Ex: A.C obj2 = new A.C();

*/
package com.corejava.c04_oops.c04_innerclass;

class A
{
    int age;
    public void show()
    {
        System.out.println("In show");
    }
    class B
    {
      public void config()
      {
          System.out.println("In config");
      }
    }   
    static class C
    {
      public void test()
      {
          System.out.println("In test");
      }
    }   
}
public class InnerClass 
{
    public static void main(String args[])
    {
        A obj = new A();
        obj.show();

        A.B obj1 = obj.new B();
        obj1.config();

        A.C obj2 = new A.C();
        obj2.test();
    }
}
