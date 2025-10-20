package lab_07.command;

public class AirConditionerEnergySaveCommand implements ICommand {
    private final AirConditioner ac;
    private String prevMode = "Обычный";

    public AirConditionerEnergySaveCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        prevMode = "Обычный";
        ac.setMode("Энергосбережение");
        ac.turnOn();
    }

    public void undo() {
        ac.setMode(prevMode);
    }
}

