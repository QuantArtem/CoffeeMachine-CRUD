public abstract class Action implements Element {
    protected Element target;

    public Action(Element target) {
        this.target = target;
    }

    public abstract void execute();
}