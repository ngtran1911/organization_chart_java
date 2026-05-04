public abstract class Component {
    protected int level;

    public Component(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public abstract void print();
}
