package main.java.org.example;

/**
 * Конкретний відвідувач для підрахунку кількості елементів певного типу.
 */
public class ElementCounter implements Visitor {
  private int buttonCount = 0;
  private int panelCount = 0;

  @Override
  public void visit(Button button) {
    System.out.println("LOG: ElementCounter відвідує Button " + button.getName());
    buttonCount++;
  }

  @Override
  public void visit(Panel panel) {
    System.out.println("LOG: ElementCounter відвідує Panel " + panel.getName());
    panelCount++;
    // Патерн Visitor часто передбачає, що Візитер сам керує обходом дітей,
    // або об'єкт структури робить це. Тут реалізуємо обхід всередині візитера.
    for (UIElement child : panel.getChildren()) {
      child.accept(this);
    }
  }

  /**
   * Print report.
   */
  public void printReport() {
    System.out.println("=== Результат підрахунку ===");
    System.out.println("Кнопок: " + buttonCount);
    System.out.println("Панелей: " + panelCount);
  }
}