package main.java.org.example;

/**
 * Інтерфейс Відвідувача (Visitor).
 * Оголошує методи для "відвідування" кожного конкретного типу елемента структури.
 */
public interface Visitor {
  /**
   * Відвідує кнопку.
   *
   * @param button елемент типу Button.
   */
  void visit(Button button);

  /**
   * Відвідує панель.
   *
   * @param panel елемент типу Panel.
   */
  void visit(Panel panel);
}