package lab_07.command;

public class AirConditioner {
    private boolean on = false;
    private String mode = "Обычный";

    public void turnOn() {
        on = true;
        System.out.println("Кондиционер включен. Режим: " + mode);
    }

    public void turnOff() {
        on = false;
        System.out.println("Кондиционер выключен.");
    }

    public void setMode(String mode) {
        this.mode = mode;
        System.out.println("Кондиционер режим: " + mode);
    }
}
