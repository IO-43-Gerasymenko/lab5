package main.java.org.example;

/**
 * Інтерфейс Expression (Абстрактний вираз).
 * Оголошує метод interpret.
 */
public interface Expression {
  /**
   * Інтерпретує вираз у заданому контексті.
   *
   * @param context контекст зі значеннями змінних.
   * @return результат логічного обчислення.
   */
  boolean interpret(Context context);
}