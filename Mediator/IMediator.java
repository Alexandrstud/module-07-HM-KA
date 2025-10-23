package m7.hm.Mediator;

public interface IMediator {
    void registerUser(User user);
    void removeUser(User user);
    void broadcastMessage(String message, User sender);
    void sendPrivateMessage(String message, User sender, String recipientName);
}