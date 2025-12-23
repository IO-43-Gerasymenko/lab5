package main.java.org.example;

/**
 * Нетермінальний вираз логічного "NOT".
 */
public class NotExpression implements Expression {
  private Expression expr;

  /**
   * Instantiates a new Not expression.
   *
   * @param expr the expr
   */
  public NotExpression(Expression expr) {
    this.expr = expr;
  }

  @Override
  public boolean interpret(Context context) {
    System.out.println("LOG: Calculating NOT");
    return !expr.interpret(context);
  }
}