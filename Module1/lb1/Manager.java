package Module1.lb1;

// Класс Менеджер
public class Manager extends Employee {
    private double fixedSalary;
    private double bonus;

    public Manager(String name, int id, double fixedSalary, double bonus) {
        super(name, id, "Менеджер");
        this.fixedSalary = fixedSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return fixedSalary + bonus;
    }
}
