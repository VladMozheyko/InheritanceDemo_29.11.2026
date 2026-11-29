package org.example;

/**
 * Предок для всех работнкиов в нем содержится общая информация, которая будет нужна каждому работнику
 * После того как класс стал абстрактным, мы можем создавать методы без реализации - мы обязываем наследника класса создать эту
 * реализацию. Прием называется программирование по контракту
 */
public abstract class Employee {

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

    public abstract void doSpecificWork();
}
