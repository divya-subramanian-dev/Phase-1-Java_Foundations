/*
Record classes:-
-> record class internally conatins canonical constructor , getter methods ,tostring() ,equals() hashcode() methods 
-> by default variable are private , instance variable
-> always define instanc evariable in paranthesis
-> allow to create more methods in record class
-> allow to create default constructor in record class
-> not allow to extend other class becaude record class extend record class internally
-> allow to implement any interface
*/

// class Alien
// {
//     private int id;
//     private String name;
    
//     public Alien(int id, String name) {
//         this.id = id;
//         this.name = name;
//     }

//     public int getId() {
//         return id;
//     }

//     public String getName() {
//         return name;
//     }

//     @Override
//     public String toString() {
//         return "Alien [id=" + id + ", name=" + name + "]";
//     }

//     @Override
//     public int hashCode() {
//         final int prime = 31;
//         int result = 1;
//         result = prime * result + id;
//         result = prime * result + ((name == null) ? 0 : name.hashCode());
//         return result;
//     }

//     @Override
//     public boolean equals(Object obj) {
//         if (this == obj)
//             return true;
//         if (obj == null)
//             return false;
//         if (getClass() != obj.getClass())
//             return false;
//         Alien other = (Alien) obj;
//         if (id != other.id)
//             return false;
//         if (name == null) {
//             if (other.name != null)
//                 return false;
//         } else if (!name.equals(other.name))
//             return false;
//         return true;
//     }    
// }
// class RecordClass
// {
//     public static void main(String args[])
//     {
//         Alien a1 = new Alien(1,"Divya");
//         Alien a2 = new Alien(1,"Divya");
//         System.out.println(a1);
//         System.out.println(a1.getName());
//         System.out.println(a1.equals(a2));
//     }
// }
package com.corejava.c06_advanced;

record Alien(int id,String name) implements Cloneable
{
   // int age; ->error not allow to define instance variable here
    //default constructor
    public Alien()
    {
        this(0,"");
    }
    //already constructor present why twice is 
    // public Alien(int id,String name)
    // {
    //     if(id==0)
    //         throw new IllegalArgumentException("Id cannot be zero");
    //     this.id=id;
    //     this.name=name;
    // }
    //compact canonical constructor
    public Alien
    {
        if(id==0)
        {
            throw new IllegalArgumentException("Id cannot be zero");
        }
    }
    public void show()
    {
        System.out.println("Hi Divya");
    }
}

class RecordClass
{
    public static void main(String args[])
    {
        Alien a1 = new Alien(1,"Divya");
        Alien a2 = new Alien(1,"Divya");
        Alien a3 = new Alien();
        Alien a4 = new Alien(0,"Harini");
        System.out.println(a1);
        System.out.println(a1.name());
        System.out.println(a1.equals(a2));
        System.out.println(a3);
       System.out.println(a4); // shows error
    }
}