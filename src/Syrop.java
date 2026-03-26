public class Syrop extends Ingredient {
    public Syrop(double netMass) { super(netMass); }

    @Override
    public String getDescription() { return "Сироп (" + getNetMass() + " мл)"; }
}