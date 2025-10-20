package lab_07.mediator;

public interface IMediator {
    void sendMessage(String message, User sender, String group);
    void sendPrivateMessage(String message, User sender, String receiverName);
    void registerUser(User user, String group);
    void unregisterUser(User user);
    void showHistory();
}
