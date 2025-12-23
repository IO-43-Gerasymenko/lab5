package main.java.org.example;

/**
 * Термінальний вираз для змінної.
 */
public class VariableExpression implements Expression {
  private String name;

  /**
   * Instantiates a new Variable expression.
   *
   * @param name the name
   */
  public VariableExpression(String name) {
    this.name = name;
  }

  @Override
  public boolean interpret(Context context) {
    boolean val = context.getVariable(name);
    System.out.println("LOG: Interpret Variable '" + name + "' -> " + val);
    return val;
  }
}