package main.java.org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * Клас Context.
 * Зберігає значення змінних для інтерпретації логічних виразів.
 */
public class Context {
  private Map<String, Boolean> variables = new HashMap<>();

  /**
   * Встановити значення змінної.
   *
   * @param name  назва змінної.
   * @param value значення (true/false).
   */
  public void setVariable(String name, boolean value) {
    variables.put(name, value);
  }

  /**
   * Отримати значення змінної.
   *
   * @param name назва змінної.
   * @return булеве значення.
   */
  public boolean getVariable(String name) {
    // Якщо змінна не знайдена, за замовчуванням повертаємо false (або можна кинути виключення)
    return variables.getOrDefault(name, false);
  }
}