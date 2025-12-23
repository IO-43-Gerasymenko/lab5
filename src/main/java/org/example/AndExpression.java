package main.java.org.example;

/**
 * Нетермінальний вираз логічного "AND".
 */
public class AndExpression implements Expression {
  private Expression expr1;
  private Expression expr2;

  /**
   * Instantiates a new And expression.
   *
   * @param expr1 the expr 1
   * @param expr2 the expr 2
   */
  public AndExpression(Expression expr1, Expression expr2) {
    this.expr1 = expr1;
    this.expr2 = expr2;
  }

  @Override
  public boolean interpret(Context context) {
    System.out.println("LOG: Calculating AND");
    return expr1.interpret(context) && expr2.interpret(context);
  }
}