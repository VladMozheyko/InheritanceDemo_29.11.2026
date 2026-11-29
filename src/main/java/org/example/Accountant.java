package org.example;

/**
 * Наследуемся от класса Employee
 */
public class Accountant extends Employee implements IEmployee{

    String qualification;

    /**
     * Конструктор принимает параметры, которые нужна конструктору предка
     * @param name
     * @param position
     * @param wages
     */
    public Accountant(String name, String position, Double wages) {
        super(name, position, wages);  // super - ссылка на родителя. Передаем параметры в конструктор родителя
    }

    /**
     * Конструктор принимает параметры, которые нужна конструктору предка
     * @param name
     * @param position
     * @param wages
     */
    public Accountant(String name, String position, Double wages, String qualification) {
        super(name, position, wages);  // super - ссылка на родителя. Передаем параметры в конструктор родителя
        this.qualification = qualification; // this - ссылка на текущий экземпляр класса. По факту даем команду присвоить qualification текущему полю в классу Accountant
    }

    @Override
    public void doSpecificWork(){
        System.out.println(name + " has " + qualification + " and does accountant's thing");
    }

}
