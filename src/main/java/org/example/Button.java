package main.java.org.example;

/**
 * Клас Button (лист дерева).
 * Простий елемент, що не містить підлеглих.
 */
public class Button implements UIElement {
  private String name;

  /**
   * Instantiates a new Button.
   *
   * @param name the name
   */
  public Button(String name) {
    this.name = name;
  }

  /**
   * Gets name.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Реалізація методу accept.
   * Викликає відповідний метод visit у відвідувача.
   */
  @Override
  public void accept(Visitor visitor) {
    System.out.println("Button (" + name + "): викликано accept()");
    visitor.visit(this);
  }
}