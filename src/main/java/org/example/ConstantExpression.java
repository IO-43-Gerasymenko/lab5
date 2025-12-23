package main.java.org.example;

/**
 * Термінальний вираз для константи (true/false).
 */
public class ConstantExpression implements Expression {
  private boolean value;

  /**
   * Instantiates a new Constant expression.
   *
   * @param value the value
   */
  public ConstantExpression(boolean value) {
    this.value = value;
  }

  @Override
  public boolean interpret(Context context) {
    System.out.println("LOG: Interpret Constant: " + value);
    return value;
  }
}