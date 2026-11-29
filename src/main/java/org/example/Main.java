package org.example;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Accountant accountant = new Accountant("Vlad", "Senior", 10000.0);
        accountant.work();

        Accountant accountant1 = new Accountant("Katya", "Senior", 12000.0, " 5 years practice");
        accountant1.doSpecificWork();

        accountant.doSpecificWork();

        ArrayList<String> tools = new ArrayList<>();
        tools.add("Docker");
        tools.add("Git");
        tools.add("Shell");
        tools.add("Bash");
        Programmer programmer = new Programmer("Gleb", "Senior", 10000.0, tools);

        programmer.work();

        programmer.showTools();

        programmer.doSpecificWork();

        Secretary secretary = new Secretary("Sveta", "Secretary", 5000.0);

        secretary.work();
        // Обратите вмнимание - мы не переопределили этот метод, поэотму он получаем реализацию от родителя
        secretary.doSpecificWork();

    }
}