public class Addsome extends Action {
    public Addsome(Element target) { super(target); }

    @Override
    public void execute() {
        System.out.println("Перемешиваем: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Перемешиваем [" + target.getDescription() + "]";
    }
}