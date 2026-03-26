public class Beat extends Action {
    public Beat(Element target) { super(target); }

    @Override
    public void execute() {
        System.out.println("Вспениваем: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Вспениваем [" + target.getDescription() + "]";
    }
}