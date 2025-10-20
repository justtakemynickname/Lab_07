package lab_07.mediator;

public class User {
    private final IMediator mediator;
    private final String name;

    public User(IMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void send(String message, String group) {
        System.out.println(name + " отправляет в " + group + ": " + message);
        mediator.sendMessage(message, this, group);
    }

    public void sendPrivate(String message, String receiverName) {
        System.out.println(name + " отправляет личное сообщение: " + message + " -> " + receiverName);
        mediator.sendPrivateMessage(message, this, receiverName);
    }

    public void receiveMessage(String message) {
        System.out.println(name + " получил сообщение: " + message);
    }
}
