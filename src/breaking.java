public class breaking extends Action {
    public breaking(Element target) { super(target); }

    @Override
    public void execute() {
        System.out.println("Перемалываем: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Перемалываем [" + target.getDescription() + "]";
    }
}