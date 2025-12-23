package main.java.org.example;

/**
 * The type Main.
 */
public class Main {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("ЗАВДАННЯ 1 (ВАРІАНТ 0): Visitor Pattern");
        System.out.println("==========================================");

        // 1. Створення ієрархічної структури
        Panel rootPanel = new Panel("RootPanel");
        Panel subPanel = new Panel("SubPanel");

        Button btn1 = new Button("Ok");
        Button btn2 = new Button("Cancel");
        Button btn3 = new Button("Help");

        // Компонування
        subPanel.addElement(btn1);
        subPanel.addElement(btn2);

        rootPanel.addElement(subPanel);
        rootPanel.addElement(btn3);

        // 2. Створення візитера
        ElementCounter counter = new ElementCounter();

        // 3. Запуск відвідувача
        System.out.println("-> Починаємо обхід структури...");
        rootPanel.accept(counter);

        // 4. Вивід результату
        counter.printReport();

        System.out.println("\n==========================================");
        System.out.println("ЗАВДАННЯ 2 (ВАРІАНТ 6): Interpreter Pattern");
        System.out.println("==========================================");

        // Формула: (x AND y) OR (NOT z)

        // 1. Створення термінальних виразів (змінних)
        Expression x = new VariableExpression("x");
        Expression y = new VariableExpression("y");
        Expression z = new VariableExpression("z");

        // 2. Комбінування у складний вираз
        Expression xAndY = new AndExpression(x, y);
        Expression notZ = new NotExpression(z);
        Expression finalExpression = new OrExpression(xAndY, notZ);

        // 3. Налаштування контексту
        Context context = new Context();
        context.setVariable("x", true);
        context.setVariable("y", false);
        context.setVariable("z", false); // NOT false -> true

        System.out.println("-> Контекст: x=true, y=false, z=false");
        System.out.println("-> Вираз: (x && y) || !z");

        // 4. Обчислення
        boolean result = finalExpression.interpret(context);

        System.out.println("\n-> Результат обчислення: " + result);
    }
}