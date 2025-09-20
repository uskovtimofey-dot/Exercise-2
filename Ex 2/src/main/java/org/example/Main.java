package org.example;


public class Main {
    public static void main(String[] args) {
        WorkerProfile person1=new WorkerProfile("Jone", 25, 1000);
        DriverProfile person2= new DriverProfile("Tim", 48, 400000, "A");
        System.out.println(person1.profillInfo());
        System.out.println(person2.profillInfo());
        person1.setName("Alex");
        person2.setDrivingLicence("B,C");
        person2.setAge(24);
        System.out.println(person1.profillInfo());
        System.out.println(person2.profillInfo());

    }
}