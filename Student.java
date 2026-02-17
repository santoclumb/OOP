// Задание 2, 3 и доп. задание

public class Student extends Person {

    private double gpa;

    // конструктор — вызываем super для инициализации полей родителя
    public Student(String name, int age, double gpa) {
        super(name, age);   // вызов конструктора Person
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void study() {
        System.out.println("Студент учится");
    }

    // доп. задание — переопределяем toString
    @Override
    public String toString() {
        return "Имя: " + getName() + ", Возраст: " + getAge() + ", GPA: " + getGpa();
    }

    public static void main(String[] args) {
        Student s = new Student("Иван", 18, 3.7);

        s.study();
        System.out.println(s);  // вызовет наш toString

        System.out.println("Имя: " + s.getName());
        System.out.println("Возраст: " + s.getAge());
        System.out.println("GPA: " + s.getGpa());
    }
}
