package lab_07.command;

public class AirConditionerOffCommand implements ICommand {
    private final AirConditioner ac;

    public AirConditionerOffCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        ac.turnOff();
    }

    public void undo() {
        ac.turnOn();
    }
}
