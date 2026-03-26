import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static DrinkDatabase db = new DrinkDatabase();

    public static void main(String[] args) {
        System.out.println("     УПРАВЛЕНИЯ КОФЕМАШИНОЙ");

        while (true) {
            System.out.println("\nГЛАВНОЕ МЕНЮ:");
            System.out.println("1. Посмотреть меню напитков");
            System.out.println("2. Создать новый напиток");
            System.out.println("3. Удалить напиток");
            System.out.println("4. Редактировать рецепт");
            System.out.println("5. Выход");

            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showMenu();
                    break;
                case "2":
                    createNewDrink();
                    break;
                case "3":
                    deleteDrink();
                    break;
                case "4":
                    editExistingDrink();
                    break;
                case "5":
                    System.out.println("Завершение работы...");
                    return;
                default:
                    System.out.println("Неверный ввод, попробуйте снова.");
            }
        }
    }

    private static void showMenu() {
        db.printMenu();
        System.out.print("Введите название напитка, чтобы увидеть рецепт: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) {
            Drink d = db.read(name);
            if (d != null) d.printRecipe();
            else System.out.println("Напиток не найден.");
        }
    }

    private static void createNewDrink() {
        System.out.print("Введите название нового напитка: ");
        String name = scanner.nextLine();
        Drink newDrink = new Drink(name);

        boolean addingSteps = true;
        while (addingSteps) {
            System.out.println("\nРецепт '" + name + "':");
            System.out.println("1. Добавить действие (и ингредиент к нему)");
            System.out.println("2. Завершить и сохранить в базу");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                Action action = ActionFactory.pickAction(scanner);
                newDrink.addStep(action);
                System.out.println("Шаг добавлен в рецепт.");
            } else if (choice.equals("2")) {
                addingSteps = false;
            }
        }
        db.create(newDrink);
    }


    private static void deleteDrink() {
        System.out.print("Введите название напитка для удаления: ");
        String name = scanner.nextLine();
        db.delete(name);
    }
    private static void editExistingDrink() {
        System.out.print("Введите название напитка, который хотите изменить: ");
        String oldName = scanner.nextLine();

        Drink found = db.read(oldName);

        if (found != null) {
            System.out.println("Напиток найден. Сейчас мы создадим его новую версию.");

            System.out.print("Введите НОВОЕ название для этого напитка (или то же самое): ");
            String newName = scanner.nextLine();
            Drink updatedDrink = new Drink(newName);

            boolean addingSteps = true;
            while (addingSteps) {
                System.out.println("\nРедактирование '" + newName + "'. Добавьте шаги:");
                System.out.println("1. Добавить действие");
                System.out.println("2. Завершить редактирование");
                System.out.print("Выбор: ");

                String choice = scanner.nextLine();
                if (choice.equals("1")) {
                    updatedDrink.addStep(ActionFactory.pickAction(scanner));
                } else if (choice.equals("2")) {
                    addingSteps = false;
                }
            }
            db.update(oldName, updatedDrink);
        } else {
            System.out.println("Напиток с таким названием не существует.");
        }
    }
}