package main.java.org.example;

/**
 * Нетермінальний вираз логічного "OR".
 */
public class OrExpression implements Expression {
  private Expression expr1;
  private Expression expr2;

  /**
   * Instantiates a new Or expression.
   *
   * @param expr1 the expr 1
   * @param expr2 the expr 2
   */
  public OrExpression(Expression expr1, Expression expr2) {
    this.expr1 = expr1;
    this.expr2 = expr2;
  }

  @Override
  public boolean interpret(Context context) {
    System.out.println("LOG: Calculating OR");
    return expr1.interpret(context) || expr2.interpret(context);
  }
}