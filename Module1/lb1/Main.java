package Module1.lb1;

// Главный класс для тестирования
public class Main {
    public static void main(String[] args) {
        Employee worker1 = new Worker("Иван Иванов", 1, 500, 160);   // 500 за час, 160 часов
        Employee worker2 = new Worker("Петр Петров", 2, 450, 150);
        Employee manager1 = new Manager("Светлана Сидорова", 3, 60000, 15000);

        // Полиморфизм: разные классы в одном массиве
        Employee[] employees = { worker1, worker2, manager1 };

        System.out.println("Список сотрудников и их зарплаты:");
        for (Employee e : employees) {
            e.displayInfo();
        }
    }
}
