package lab_07;

import lab_07.command.*;
import lab_07.template.*;
import lab_07.mediator.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        demoCommand();
        System.out.println("\n---------------------------\n");
        demoTemplate();
        System.out.println("\n---------------------------\n");
        demoMediator();
    }

    static void demoCommand() {
        System.out.println("=== Command Demo ===");
        Light light = new Light();
        Television tv = new Television();
        AirConditioner ac = new AirConditioner();
        AudioSystem audio = new AudioSystem();

        RemoteControl remote = new RemoteControl();

        remote.setCommand(0, new LightOnCommand(light), new LightOffCommand(light));
        remote.setCommand(1, new TelevisionOnCommand(tv), new TelevisionOffCommand(tv));
        remote.setCommand(2, new AirConditionerOnCommand(ac), new AirConditionerOffCommand(ac));
        remote.setCommand(3, new AudioOnCommand(audio), new AudioOffCommand(audio));
        remote.setCommand(4, new AirConditionerEnergySaveCommand(ac), null);

        remote.pressOnButton(0);
        remote.pressOffButton(0);
        remote.pressUndoButton();

        remote.pressOnButton(1);
        remote.pressOffButton(1);

        remote.pressOnButton(5);

        MacroCommand partyOn = new MacroCommand(Arrays.asList(
                new LightOnCommand(light),
                new TelevisionOnCommand(tv),
                new AudioOnCommand(audio)
        ));

        MacroCommand partyOff = new MacroCommand(Arrays.asList(
                new AudioOffCommand(audio),
                new TelevisionOffCommand(tv),
                new LightOffCommand(light)
        ));

        remote.setCommand(5, partyOn, partyOff);
        remote.pressOnButton(5);
        remote.pressUndoButton();

        remote.pressOnButton(2);
        remote.pressOffButton(2);
        remote.pressOnButton(4);

        remote.showLogs();
    }

    static void demoTemplate() {
        System.out.println("=== Template Method Demo ===");
        Tea tea = new Tea();
        Coffee coffee = new Coffee();
        HotChocolate hotChoc = new HotChocolate();
        Coffee coffeeNoCondiments = new Coffee(true);

        System.out.println("Чай:");
        tea.prepareRecipe();

        System.out.println("\nКофе:");
        coffee.prepareRecipe();

        System.out.println("\nГорячий шоколад:");
        hotChoc.prepareRecipe();

        System.out.println("\nКофе без добавок:");
        coffeeNoCondiments.prepareRecipe();

        Coffee broken = new Coffee();
        broken.setHasIngredients(false);
        System.out.println("\nКофе с отсутствием ингредиентов:");
        broken.prepareRecipe();
    }

    static void demoMediator() {
        System.out.println("=== Mediator Demo ===");
        ChatMediator mediator = new ChatMediator();
        User alice = new User(mediator, "Алиса");
        User bob = new User(mediator, "Боб");
        User charlie = new User(mediator, "Чарли");

        mediator.registerUser(alice, "общий");
        mediator.registerUser(bob, "общий");
        mediator.registerUser(charlie, "рабочий");

        alice.send("Привет всем!", "общий");
        bob.send("Привет, Алиса!", "общий");

        alice.sendPrivate("Привет, Чарли!", "Чарли");

        mediator.unregisterUser(charlie);

        alice.send("Чарли больше не в чате", "общий");

        User ghost = new User(mediator, "Призрак");
        ghost.send("Я не зарегистрирован", "общий");

        mediator.showHistory();
    }
}
