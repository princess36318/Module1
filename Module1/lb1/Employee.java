package Module1.lb1;

// Базовый абстрактный класс
public abstract class Employee {
    protected String name;
    protected int id;
    protected String position;

    public Employee(String name, int id, String position) {
        this.name = name;
        this.id = id;
        this.position = position;
    }

    // Абстрактный метод: расчет зарплаты
    public abstract double calculateSalary();

    public void displayInfo() {
        System.out.println("ID: " + id + ", Имя: " + name +
                ", Должность: " + position +
                ", Зарплата: " + calculateSalary());
    }
}
