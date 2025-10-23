package m7.hm.Mediator;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ChatRoom implements IMediator {
    private final String roomName;
    // LinkedHashMap чтобы сохранять порядок присоединения (можно поменять)
    private final Map<String, User> users = Collections.synchronizedMap(new LinkedHashMap<>());

    public ChatRoom(String roomName) {
        this.roomName = roomName;
    }

    @Override
    public void registerUser(User user) {
        if (user == null) return;
        String uname = user.getName();
        synchronized (users) {
            if (users.containsKey(uname)) {
                user.receive(null, "Cannot join: user with name '" + uname + "' already in chat.");
                return;
            }
            users.put(uname, user);
        }
        // Устанавливаем ссылка mediator уже установлена в joinChat, но безопасно присвоить снова:
        user.mediator = this;
        broadcastSystemMessage(uname + " has joined the chat.");
    }

    @Override
    public void removeUser(User user) {
        if (user == null) return;
        String uname = user.getName();
        boolean removed;
        synchronized (users) {
            removed = users.remove(uname) != null;
        }
        if (removed) {
            broadcastSystemMessage(uname + " has left the chat.");
        } else {
            user.receive(null, "Cannot leave: you are not part of this chat.");
        }
    }

    @Override
    public void broadcastMessage(String message, User sender) {
        if (sender == null) return;
        String senderName = sender.getName();
        synchronized (users) {
            if (!users.containsKey(senderName)) {
                sender.receive(null, "Message not sent: you are not a member of chat '" + roomName + "'.");
                return;
            }
            for (User user : users.values()) {
                if (!user.getName().equals(senderName)) {
                    user.receive(senderName, message);
                }
            }
        }
    }

    @Override
    public void sendPrivateMessage(String message, User sender, String recipientName) {
        if (sender == null) return;
        String senderName = sender.getName();
        synchronized (users) {
            if (!users.containsKey(senderName)) {
                sender.receive(null, "Private message not sent: you are not a member of chat '" + roomName + "'.");
                return;
            }
            User recipient = users.get(recipientName);
            if (recipient == null) {
                sender.receive(null, "User '" + recipientName + "' not found in chat.");
                return;
            }
            // Отправляем личное сообщение только получателю
            recipient.receive(senderName + " (private)", message);
            // Подтверждение отправителю
            sender.receive(null, "Private message sent to " + recipientName + ".");
        }
    }

    private void broadcastSystemMessage(String message) {
        synchronized (users) {
            for (User user : users.values()) {
                user.receive(null, "[" + roomName + "] " + message);
            }
        }
    }

    // Для тестирования / отладки — получить количество пользователей
    public int userCount() {
        synchronized (users) {
            return users.size();
        }
    }
}