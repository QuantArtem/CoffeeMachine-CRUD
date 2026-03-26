public class CoffeeBean extends Ingredient {

    public CoffeeBean(double netMass) {
        super(netMass);
    }
    @Override
    public String getDescription() {
        return "Кофейное зерно (" + getNetMass() + " г)";
    }
}