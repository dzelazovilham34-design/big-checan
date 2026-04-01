import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();

        while (true) {
            printOptions();

            Scanner scanner = new Scanner(System.in);
            int option = scanner.nextInt();

            if (option == 1) {
                System.out.println("Вы выбрали добавление.");

                Car car = addCar();
                cars.add(car);

                System.out.println("Машина добавлена: " + car);

                System.out.println("------------------");
            } else if (option == 2) {
                System.out.println("Вы выбрали просмотр");
                System.out.println(cars);

                System.out.println("------------------");
            } else if (option == 3) {
                break;
            } else {
                System.out.println("Не существующая опция!");

                System.out.println("------------------");
            }
        }
    }

    private static void printOptions() {
        System.out.println("Выберите опцию:");
        System.out.println("1) Добавить машину");
        System.out.println("2) Смотреть машины");
        System.out.println("3) Завершить");
    }

    private static Car addCar() {
        Car car = new Car();

        System.out.println("Введите модель:");
        Scanner scanner = new Scanner(System.in);
        String model = scanner.next();

        car.setModel(model);

        return car;
    }

}