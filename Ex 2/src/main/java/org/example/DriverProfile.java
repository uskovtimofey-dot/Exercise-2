package org.example;

public class DriverProfile extends WorkerProfile{
    private String DrivingLicence;

    public DriverProfile(String name, int age, int salary, String drivingLicence) {
        super(name, age, salary);
        this.DrivingLicence = drivingLicence;
    }
    public String profillInfo(){
        String info="Имя:"+getName()+", возраст:"+String.valueOf(getAge())+", зарплата:"+String.valueOf(getSalary())+", категория прав:"+getDrivingLicence();;
        return info;
    }
    public String getDrivingLicence() {return DrivingLicence;}

    public void setDrivingLicence(String drivingLicence) {this.DrivingLicence = drivingLicence;}
}

