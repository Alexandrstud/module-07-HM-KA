package m7.hm.Mediator;

public class Main {
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom("General");

        ChatUser alice = new ChatUser("Alice");
        ChatUser bob = new ChatUser("Bob");
        ChatUser carol = new ChatUser("Carol");
        ChatUser dave = new ChatUser("Dave");

        alice.joinChat(chat);
        bob.joinChat(chat);

        alice.sendMessage("Hello everyone!");
        bob.sendMessage("Hi Alice!");

        bob.sendPrivateMessage("Alice", "This is a private note.");

        alice.sendPrivateMessage("Eve", "Are you there?");

        dave.sendMessage("Am I heard?");

        carol.joinChat(chat);
        carol.sendMessage("Hello, I'm Carol!");

        dave.joinChat(chat);
        dave.sendMessage("Now I'm in the chat.");

        bob.leaveChat();

        bob.sendMessage("I said goodbye already.");

        alice.sendPrivateMessage("Bob", "Are you still here?");

        alice.leaveChat();

        System.out.println("Users remaining in chat: " + chat.userCount());
    }
}