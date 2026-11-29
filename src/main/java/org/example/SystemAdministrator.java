package org.example;

public class SystemAdministrator extends Employee implements IEmployee{

    public SystemAdministrator(String name, String position, Double wages) {
        super(name, position, wages);
    }

    @Override
    public void doSpecificWork() {
        System.out.println(name + " does admin's business");
    }
}
