package org.example;

/**
 * Предок для всех работнкиов в нем содержится общая информация, которая будет нужна каждому работнику
 */
public class Employee {

    String name;
    String position;
    Double wages;

    public Employee(String name, String position, Double wages) {
        this.name = name;
        this.position = position;
        this.wages = wages;
    }

    public void work(){
        System.out.println(name + " is working");
    }

    public Double getWages() {
        return wages;
    }

    public void setWages(Double wages) {
        this.wages = wages;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void doSpecificWork(){
        System.out.println(name + " does specific thing");
    }
}
