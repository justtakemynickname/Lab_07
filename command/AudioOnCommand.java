package lab_07.command;

public class AudioOnCommand implements ICommand {
    private final AudioSystem audio;

    public AudioOnCommand(AudioSystem audio) {
        this.audio = audio;
    }

    public void execute() {
        audio.turnOn();
    }

    public void undo() {
        audio.turnOff();
    }
}
