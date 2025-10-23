package m7.hm.Mediator;

public class ChatUser extends User {

    public ChatUser(String name) {
        super(name);
    }

    @Override
    public void receive(String from, String message) {
        if (from == null) {
            // Системное сообщение
            System.out.println("[" + name + "] (system): " + message);
        } else {
            System.out.println("[" + name + "] " + from + ": " + message);
        }
    }
}