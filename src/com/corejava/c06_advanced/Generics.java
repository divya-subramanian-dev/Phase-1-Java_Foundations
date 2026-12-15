// If mention class as generics then mention the type in common while object creation
package com.corejava.c06_advanced;

class Office<T,K>
{
    T EmployeeDetails;
    K EmployerDetails;

    public Office(T employeeDetails, K employerDetails) 
    {
        EmployeeDetails = employeeDetails;
        EmployerDetails = employerDetails;
    }

    public T getEmployeeDetails() 
    {
        return EmployeeDetails;
    }
    public K getEmployerDetails() 
    {
        return EmployerDetails;
    }
}
public class Generics 
{
    public static void main(String args[])
    {
        Office<Integer,Integer> id = new Office<Integer,Integer>(101, 202);
        System.out.println(id.getEmployeeDetails());
        System.out.println(id.getEmployerDetails());

        Office<String,String> name = new Office<String,String>("Divya", "Harini");
        System.out.println(name.getEmployeeDetails());
        System.out.println(name.getEmployerDetails());
    }
}
