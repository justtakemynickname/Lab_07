package lab_07.mediator;

import java.util.*;

public class ChatMediator implements IMediator {
    private final Map<String, List<User>> groups = new HashMap<>();
    private final List<String> history = new ArrayList<>();

    public void registerUser(User user, String group) {
        groups.computeIfAbsent(group, k -> new ArrayList<>()).add(user);
        System.out.println(user.getName() + " зарегистрирован в группе " + group);
    }

    public void unregisterUser(User user) {
        boolean removed = false;
        for (List<User> list : groups.values()) {
            if (list.remove(user)) removed = true;
        }
        if (removed) System.out.println(user.getName() + " отключен от всех групп.");
        else System.out.println("Пользователь " + user.getName() + " не найден в группах.");
    }

    public void sendMessage(String message, User sender, String group) {
        List<User> list = groups.get(group);
        if (list == null || !list.contains(sender)) {
            System.out.println("Ошибка: отправитель не зарегистрирован в группе " + group);
            return;
        }
        for (User u : list) {
            if (u != sender) u.receiveMessage(sender.getName() + ": " + message);
        }
        history.add("[" + group + "] " + sender.getName() + ": " + message);
    }

    public void sendPrivateMessage(String message, User sender, String receiverName) {
        User receiver = null;
        for (List<User> list : groups.values()) {
            for (User u : list) {
                if (u.getName().equals(receiverName)) receiver = u;
            }
        }
        if (receiver == null) {
            System.out.println("Ошибка: получатель не найден - " + receiverName);
            return;
        }
        receiver.receiveMessage("(ЛС от " + sender.getName() + "): " + message);
        history.add("(ЛС) " + sender.getName() + " -> " + receiverName + ": " + message);
    }

    public void showHistory() {
        System.out.println("История переписки:");
        for (String s : history) System.out.println(s);
    }
}
