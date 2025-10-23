package m7.hm.Command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {
    private final Deque<ICommand> history;
    private final int capacity;


    public CommandInvoker(int capacity) {
        this.capacity = capacity;
        this.history = new ArrayDeque<>();
    }

    public CommandInvoker() {
        this(0);
    }

    public void executeCommand(ICommand command) {
        System.out.println("Executing command: " + command.getName());
        command.execute();
        if (capacity > 0) {
            if (history.size() == capacity) {
                history.removeFirst();
            }
        }
        history.addLast(command);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("Undo failed: no commands to undo.");
            return;
        }
        ICommand last = history.removeLast();
        System.out.println("Undoing command: " + last.getName());
        last.undo();
    }

    public void undoLast(int n) {
        if (n <= 0) {
            System.out.println("Undo skipped: n must be > 0");
            return;
        }
        System.out.println("Attempting to undo last " + n + " command(s)...");
        for (int i = 0; i < n; i++) {
            if (history.isEmpty()) {
                System.out.println("Undo stopped: no more commands to undo (attempted " + (i + 1) + " of " + n + ").");
                return;
            }
            undoLast();
        }
    }

    public int historySize() {
        return history.size();
    }
}