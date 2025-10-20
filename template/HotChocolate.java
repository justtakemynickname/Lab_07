package lab_07.template;

public class HotChocolate extends Beverage {
    protected void brew() throws Exception {
        if (!hasIngredients) throw new IllegalStateException("Нет шоколада для приготовления");
        System.out.println("Растапливание шоколада...");
    }

    protected void addCondiments() throws Exception {
        if (!hasIngredients) throw new IllegalStateException("Нет добавок для горячего шоколада");
        System.out.println("Добавление сливок и маршмеллоу...");
    }
}
