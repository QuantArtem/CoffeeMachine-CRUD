import java.util.Scanner;

public class ActionFactory {

    public static Action pickAction(Scanner scanner) {
        System.out.println("\n   Выбор действия");
        System.out.println("1. Пролить");
        System.out.println("2. Вскипятить");
        System.out.println("3. Взбить");
        System.out.println("4. Перемолоть");
        System.out.println("5. Добавить");
        System.out.println("6. Перемешать");
        System.out.print("Выбор:");

        String actionChoice = scanner.nextLine();

        Element ingredient = IngredientFactory.pickIngredient(scanner);

        switch (actionChoice) {
            case "1":
                return new Pour(ingredient);
            case "2":
                return new breaking(ingredient);
            case "3":
                return new Beat(ingredient);
            case "4":
                return new Boil(ingredient);
            case "5":
                return new Addsome(ingredient);
            case "6":
                return new Shake(ingredient);
            default:
                System.out.println("Неизвестное действие.");
                return new Pour(ingredient);
        }
    }
}