package lab_07.template;

public class CustomCoffee extends Coffee {
    private final String milkType;
    private final boolean addSugar;

    public CustomCoffee(String milkType, boolean addSugar) {
        this.milkType = milkType;
        this.addSugar = addSugar;
    }

    protected void addCondiments() {
        if (addSugar)
            System.out.println("Добавление сахара и " + milkType + " молока...");
        else
            System.out.println("Добавление только " + milkType + " молока...");
    }

    protected boolean wantsCondiments() {
        return true;
    }
}
