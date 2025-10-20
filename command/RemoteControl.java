package lab_07.command;

import java.util.ArrayList;
import java.util.List;

public class RemoteControl {
    private final ICommand[] onCommands = new ICommand[7];
    private final ICommand[] offCommands = new ICommand[7];
    private ICommand lastCommand;
    private final List<String> logs = new ArrayList<>();

    public void setCommand(int slot, ICommand onCommand, ICommand offCommand) {
        if (slot < 0 || slot >= onCommands.length) return;
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void pressOnButton(int slot) {
        if (slot < 0 || slot >= onCommands.length) {
            System.out.println("Ошибка: неверный слот");
            return;
        }
        ICommand cmd = onCommands[slot];
        if (cmd == null) {
            System.out.println("Ошибка: команда включения не назначена в слоте " + slot);
            logs.add("Ошибка: on-slot " + slot + " пустой");
            return;
        }
        cmd.execute();
        lastCommand = cmd;
        logs.add("Выполнена ON в слоте " + slot + " : " + cmd.getClass().getSimpleName());
    }

    public void pressOffButton(int slot) {
        if (slot < 0 || slot >= offCommands.length) {
            System.out.println("Ошибка: неверный слот");
            return;
        }
        ICommand cmd = offCommands[slot];
        if (cmd == null) {
            System.out.println("Ошибка: команда выключения не назначена в слоте " + slot);
            logs.add("Ошибка: off-slot " + slot + " пустой");
            return;
        }
        cmd.execute();
        lastCommand = cmd;
        logs.add("Выполнена OFF в слоте " + slot + " : " + cmd.getClass().getSimpleName());
    }

    public void pressUndoButton() {
        if (lastCommand == null) {
            System.out.println("Нет команды для отмены!");
            logs.add("Попытка undo, но команды нет");
            return;
        }
        lastCommand.undo();
        logs.add("Undo выполнен: " + lastCommand.getClass().getSimpleName());
        lastCommand = null;
    }

    public void showLogs() {
        System.out.println("Журнал команд:");
        for (String s : logs) System.out.println(s);
    }
}
