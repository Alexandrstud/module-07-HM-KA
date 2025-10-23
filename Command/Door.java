package m7.hm.Command;

public class Door {
    private final String name;
    private boolean open;

    public Door(String name) {
        this.name = name;
        this.open = false;
    }

    public void open() {
        if (!open) {
            open = true;
            System.out.println(name + ": Door is OPEN");
        } else {
            System.out.println(name + ": Door was already OPEN");
        }
    }

    public void close() {
        if (open) {
            open = false;
            System.out.println(name + ": Door is CLOSED");
        } else {
            System.out.println(name + ": Door was already CLOSED");
        }
    }

    public boolean isOpen() {
        return open;
    }

    public String getName() {
        return name;
    }
}