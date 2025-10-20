package lab_07.command;

public class AudioSystem {
    private boolean on = false;

    public void turnOn() {
        on = true;
        System.out.println("Аудиосистема включена.");
    }

    public void turnOff() {
        on = false;
        System.out.println("Аудиосистема выключена.");
    }
}
