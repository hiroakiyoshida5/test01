package main;

import service.Employee;
import service.FullTime;
import service.PartTime;



public class Person{
    public static void main(String[] args){
        Employee[] list = {
            new FullTime("田中", 300000),
            new PartTime("佐藤", 1200 ,100)
        };

        for (Employee e : list){
            System.out.println(e.getSalary());
        }
    }
}
