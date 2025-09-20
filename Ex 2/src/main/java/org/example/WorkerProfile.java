package org.example;

public class WorkerProfile {
    private String name;
    private int age;
    private int salary;

    public WorkerProfile(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;

    }
    public String profillInfo(){
        String info="Имя:"+getName()+", возраст:"+String.valueOf(getAge())+", зарплата:"+String.valueOf(getSalary());
    return info;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    } //проверка  аавgdd
}
