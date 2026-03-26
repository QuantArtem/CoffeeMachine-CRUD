import java.util.ArrayList;
import java.util.List;

public class Drink {
    private String name;
    private List<Element> recipeSteps;

    public Drink(String name) {
        this.name = name;
        this.recipeSteps = new ArrayList<>();
    }

    public String getName() { return name; }

    public void addStep(Element step) {
        recipeSteps.add(step);
    }
    public void printRecipe() {
        System.out.println("Рецепт: " + name);
        for (int i = 0; i < recipeSteps.size(); i++) {
            System.out.println((i + 1) + ". " + recipeSteps.get(i).getDescription());
        }
    }
}