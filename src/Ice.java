public class Ice extends Ingredient {
    public Ice(double netMass) { super(netMass); }

    @Override
    public String getDescription() { return "Молоко (" + getNetMass() + " г)"; }
}