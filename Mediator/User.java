package m7.hm.Mediator;

public abstract class User {
    protected final String name;
    protected IMediator mediator;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Попытка присоединиться к комнате
    public void joinChat(IMediator mediator) {
        if (mediator == null) {
            System.out.println(name + ": Cannot join null mediator.");
            return;
        }
        this.mediator = mediator;
        mediator.registerUser(this);
    }

    // Покинуть комнату
    public void leaveChat() {
        if (mediator == null) {
            System.out.println(name + ": Not part of any chat.");
            return;
        }
        mediator.removeUser(this);
        this.mediator = null;
    }

    // Отправка публичного сообщения через посредника
    public void sendMessage(String message) {
        if (mediator == null) {
            System.out.println(name + ": Cannot send message — not in a chat.");
            return;
        }
        mediator.broadcastMessage(message, this);
    }

    // Отправка личного сообщения конкретному пользователю
    public void sendPrivateMessage(String recipientName, String message) {
        if (mediator == null) {
            System.out.println(name + ": Cannot send private message — not in a chat.");
            return;
        }
        mediator.sendPrivateMessage(message, this, recipientName);
    }

    // Метод, который вызывает посредник при приёме сообщения
    public abstract void receive(String from, String message);
}