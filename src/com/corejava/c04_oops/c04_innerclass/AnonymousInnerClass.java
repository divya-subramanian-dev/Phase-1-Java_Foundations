/*
ANONYMOUS INNER CLASS:- 
- when we want to use a class only once use anonymous inner class 
- create a class without class keyword and wothout class name 
EX:
class Anonymous
{
    public void show()
    {
        System.out.println("In anonymous show");
    }
}
Anonymous obj = new Anonymous()
{
    public void show()
    {
        System.out.println("In anonymous inner class show");
    }
};
- While creating object for a parent class ,create a inner class what is used only once
- this method overrides parent class show method 
*/

/* 
EXAMPLE OF ABSTRACT CLASS,ANONYMOUS INNER CLASS:-
abstract class Anonymous
{
    abstract public void show();
}
public class AnonymousInnerClass 
{
    public static void main(String args[])
    {
        Anonymous obj = new Anonymous();
        obj.show();
    }
}
But we learned , for abstract class not allowed to create a object right it shows error
we have a solution for that we want to extend parent class with other clas that 
subclass must define the abstract methods right
EX:
abstract class Anonymous
{
    abstract public void show();
}
class B extends Anonymous
{
    public void show()
    {
        System.out.println("In B show");
    }
}
public class AnonymousInnerClass 
{
    public static void main(String args[])
    {
        Anonymous obj = new B();
        obj.show();
    }
}
Now question is , we are using this child class only once then we can use anonymous inner class right
EX:
abstract class Anonymous
{
    abstract public void show();
}
public class AnonymousInnerClass 
{
    public static void main(String args[])
    {
        Anonymous obj = new Anonymous()
        {
            public void show()
            {
                System.out.println("In anonymous inner class show");
            }
        };
        obj.show();
    }
}
Now in this new Anonymous() here also we creating a object right but this is not object of abstract class
actually this is object of anonymous inner class

*/
package com.corejava.c04_oops.c04_innerclass;

abstract class Anonymous
{
    abstract public void show();
}
class B extends Anonymous
{
    public void show()
    {
        System.out.println("In B show");
    }
}
public class AnonymousInnerClass 
{
    public static void main(String args[])
    {
        Anonymous obj = new Anonymous()
        {
            public void show()
            {
                System.out.println("In anonymous inner class show");
            }
        };
        obj.show();
    }
}