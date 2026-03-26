public class Water extends Ingredient {
    public Water(double netMass) { super(netMass); }

    @Override
    public String getDescription() { return "Вода (" + getNetMass() + " мл)"; }
}