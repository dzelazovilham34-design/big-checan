import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Здравствуйте, установите имя:");
        String name = input.next();

        System.out.println("Введите возраст:");
        int age = input.nextInt();

        System.out.println("Введите адрес:");
        String address = input.next();

        Person person = new Person(name, age, address);
        System.out.println(person);


    }
}// вор
class Person {
    String name;
    int age;
    String address;

    Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                '}';

    }
}