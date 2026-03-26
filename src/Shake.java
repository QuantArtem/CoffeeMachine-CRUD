public class Shake extends Action {
    public Shake(Element target) { super(target); }

    @Override
    public void execute() {
        System.out.println("Перемешиваем: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Перемешиваем [" + target.getDescription() + "]";
    }
}