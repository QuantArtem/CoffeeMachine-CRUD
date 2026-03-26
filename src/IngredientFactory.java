import java.util.Scanner;

public class IngredientFactory {

    public static Element pickIngredient(Scanner scanner) {
        System.out.println("\n   Выбор ингредиента");
        System.out.println("1. Вода");
        System.out.println("2. Кофейное зерно");
        System.out.println("3. Молоко");
        System.out.println("4. Сироп");
        System.out.println("5. Лёд");
        System.out.print("Выбор: ");

        String ingChoice = scanner.nextLine();

        System.out.print("Введите массу/объем (число): ");
        double mass;
        try {
            mass = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Введено не число. Установлено значение 0.0");
            mass = 0.0;
        }

        switch (ingChoice) {
            case "1":
                return new Water(mass);
            case "2":
                return new CoffeeBean(mass);
            case "3":
                return new Milk(mass);
            case "4":
                return new Syrop(mass);
            case "5":
                return new Ice(mass);
            default:
                System.out.println("Неверный выбор.");
                return new Water(0);
        }
    }
}