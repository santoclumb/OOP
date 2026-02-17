// Задание 2 и 3 — Наследование и super

public class Person {

    private String name;
    private int age;

    // конструктор для задания 3
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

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
        this.age = age;
    }
}
