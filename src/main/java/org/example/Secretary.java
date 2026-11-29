package org.example;

import java.util.ArrayList;

public class Secretary extends Employee implements IEmployee{

    ArrayList<String> languages = new ArrayList<>();

    public Secretary(String name, String position, Double wages) {
        super(name, position, wages);
    }

    public Secretary(String name, String position, Double wages, ArrayList<String> languages) {
        super(name, position, wages);
        this.languages = languages;
    }

    public void showTools(){
        for (int i = 0; i < languages.size(); i++) {
            System.out.print(languages.get(i) + " ");
        }
        System.out.println();
    }


    @Override
    public void doSpecificWork() {
        System.out.println(name + " does specific secretary's work");
    }


}
