package lab_07.command;

public class AirConditionerOnCommand implements ICommand {
    private final AirConditioner ac;

    public AirConditionerOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        ac.turnOn();
    }

    public void undo() {
        ac.turnOff();
    }
}
