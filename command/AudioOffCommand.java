package lab_07.command;

public class AudioOffCommand implements ICommand {
    private final AudioSystem audio;

    public AudioOffCommand(AudioSystem audio) {
        this.audio = audio;
    }

    public void execute() {
        audio.turnOff();
    }

    public void undo() {
        audio.turnOn();
    }
}
