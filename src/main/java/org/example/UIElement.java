package main.java.org.example;

/**
 * Загальний інтерфейс для елементів графічного інтерфейсу (Element).
 */
public interface UIElement {
  /**
   * Метод для прийому відвідувача.
   *
   * @param visitor об'єкт, що реалізує інтерфейс Visitor.
   */
  void accept(Visitor visitor);
}