package org.example;

/**
 * Данный класс не имеет специфических задач, поэтому нас устроит только наследование от Employee
 */
public class Maintenance extends Employee{

    public Maintenance(String name, String position, Double wages) {
        super(name, position, wages);
    }
}
