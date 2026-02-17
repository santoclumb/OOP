// Задание 1 — Инкапсуляция

public class Task1_Student {

    private String name;
    private int age;
    private double gpa;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16) {
            System.out.println("Ошибка: возраст должен быть не меньше 16");
        } else {
            this.age = age;
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0 || gpa > 4) {
            System.out.println("Ошибка: GPA должен быть от 0 до 4");
        } else {
            this.gpa = gpa;
        }
    }

    public static void main(String[] args) {
        Task1_Student s = new Task1_Student();

        s.setName("Иван");
        s.setAge(20);
        s.setGpa(3.5);

        System.out.println("Имя: " + s.getName());
        System.out.println("Возраст: " + s.getAge());
        System.out.println("GPA: " + s.getGpa());

        // проверяем некорректные значения
        s.setAge(14);       // должна быть ошибка
        s.setGpa(5.0);      // должна быть ошибка
    }
}
