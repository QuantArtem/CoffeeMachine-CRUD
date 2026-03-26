public class Boil extends Action {
    public Boil(Element target) {
        super(target);
    }

    @Override
    public void execute() {
        System.out.println("Кипятим: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Вскипятить [" + target.getDescription() + "]";
    }
}