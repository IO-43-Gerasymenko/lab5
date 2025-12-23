package main.java.org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас Panel (контейнер).
 * Може містити інші елементи UIElement (Button або Panel).
 */
public class Panel implements UIElement {
  private String name;
  private List<UIElement> children = new ArrayList<>();

  /**
   * Instantiates a new Panel.
   *
   * @param name the name
   */
  public Panel(String name) {
    this.name = name;
  }

  /**
   * Add element.
   *
   * @param element the element
   */
  public void addElement(UIElement element) {
    children.add(element);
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
   * Gets children.
   *
   * @return the children
   */
  public List<UIElement> getChildren() {
    return children;
  }

  /**
   * Реалізація методу accept.
   * Викликає visit для себе, а логіка обходу дітей зазвичай делегується візитеру або реалізується тут.
   * У класичному Visitor ітерація часто буває відповідальністю ітератора або самого візитера,
   * але для простоти передамо управління візитеру.
   */
  @Override
  public void accept(Visitor visitor) {
    System.out.println("Panel (" + name + "): викликано accept()");
    visitor.visit(this);
  }
}