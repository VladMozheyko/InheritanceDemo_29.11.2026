package org.example;

import java.util.ArrayList;

public class Programmer extends Employee implements IEmployee{

    ArrayList<String> tools = new ArrayList<>();  // Список навыков

    public Programmer(String name, String position, Double wages) {
        super(name, position, wages);
    }

    public Programmer(String name, String position, Double wages, ArrayList<String> tools) {
        super(name, position, wages);
        this.tools = tools;
    }

    public void showTools(){
        for (int i = 0; i < tools.size(); i++) {
            System.out.print(tools.get(i) + " ");
        }
        System.out.println();
    }

    /**
     * Переопределяем метод. Аннотация override - умный комментарий, она показывает, что этот метод есть у класса родителя
     */
    @Override
    public void doSpecificWork(){
        System.out.println(name + " does programmer's stuff");
    }
}
