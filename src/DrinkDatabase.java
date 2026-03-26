import java.util.HashMap;
import java.util.Map;

public class DrinkDatabase {
    private Map<String, Drink> database = new HashMap<>();

    public void create(Drink drink) {
        database.put(drink.getName(), drink);
        System.out.println("[Система] Напиток '" + drink.getName() + "' успешно добавлен в базу.");
    }

    public Drink read(String name) {
        return database.get(name);
    }
    public void update(String oldName, Drink newDrink) {
        if (database.containsKey(oldName)) {
            database.remove(oldName);
            database.put(newDrink.getName(), newDrink);
            System.out.println("Рецепт '" + oldName + "' обновлен на '" + newDrink.getName() + "'.");
        } else {
            System.out.println("Напиток для обновления не найден.");
        }
    }

    public void delete(String name) {
        if (database.remove(name) != null) {
            System.out.println("Напиток '" + name + "' удален из базы.");
        } else {
            System.out.println("Напиток для удаления не найден.");
        }
    }

    public void printMenu() {
        System.out.println("\n    Меню кофемашины");
        if (database.isEmpty()) {
            System.out.println("Меню пусто.");
        } else {
            for (String name : database.keySet()) {
                System.out.println("- " + name);
            }
        }
    }
}