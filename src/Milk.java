public class Milk extends Ingredient {
    public Milk(double netMass) { super(netMass); }

    @Override
    public String getDescription() { return "Молоко (" + getNetMass() + " мл)"; }
}