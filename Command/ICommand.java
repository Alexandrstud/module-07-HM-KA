package m7.hm.Command;

public interface ICommand {
    void execute();
    void undo();
    String getName();
}