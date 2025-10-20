package lab_07.template;

public class Coffee extends Beverage {
    private final boolean skipCondiments;

    public Coffee() {
        this(false);
    }

    public Coffee(boolean skipCondiments) {
        this.skipCondiments = skipCondiments;
    }

    protected void brew() throws Exception {
        if (!hasIngredients) throw new IllegalStateException("Нет кофе для заваривания");
        System.out.println("Заваривание кофе...");
    }

    protected void addCondiments() throws Exception {
        if (!hasIngredients) throw new IllegalStateException("Нет ингредиентов для добавок");
        System.out.println("Добавление сахара и молока...");
    }

    protected boolean wantsCondiments() {
        return !skipCondiments;
    }
}
