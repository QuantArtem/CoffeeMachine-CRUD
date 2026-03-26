public abstract class Ingredient implements Element {
    private double netMass;
    public Ingredient(double netMass) {
        this.netMass = netMass;
    }

    public double getNetMass() {
        return netMass;
    }
}