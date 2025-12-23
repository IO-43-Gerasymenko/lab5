package main.java.org.example;

/**
 * Клас контексту (Order).
 * Зберігає поточний стан і делегує дії відповідному об’єкту стану.
 */
class Order {
    private OrderState state;

    /**
     * Instantiates a new Order.
     */
    public Order() {
        this.state = new NewState(); // Початковий стан замовлення
    }

    /**
     * Sets state.
     *
     * @param state the state
     */
    public void setState(OrderState state) {
        this.state = state;
    }

    /**
     * Gets state name.
     *
     * @return the state name
     */
    public String getStateName() {
        return state.getClass().getSimpleName();
    }

    /**
     * Pay.
     */
    public void pay() {
        state.pay(this);
    }

    /**
     * Ship.
     */
    public void ship() {
        state.ship(this);
    }

    /**
     * Deliver.
     */
    public void deliver() {
        state.deliver(this);
    }

    /**
     * Cancel.
     */
    public void cancel() {
        state.cancel(this);
    }

    /**
     * Return order.
     */
    public void returnOrder() {
        state.returnOrder(this);
    }
}