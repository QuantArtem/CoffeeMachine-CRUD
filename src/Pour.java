public class Pour extends Action {
    public Pour(Element target) { super(target); }

    @Override
    public void execute() {
        System.out.println("Проливаем через: " + target.getDescription());
    }

    @Override
    public String getDescription() {
        return "Пролив [" + target.getDescription() + "]";
    }
}