package main.java.org.example;

/**
 * Інтерфейс стану замовлення.
 * Визначає спільні дії, які може виконувати замовлення в будь-якому стані.
 */
interface OrderState {
    /**
     * Pay.
     *
     * @param order the order
     */
    void pay(Order order);

    /**
     * Ship.
     *
     * @param order the order
     */
    void ship(Order order);

    /**
     * Deliver.
     *
     * @param order the order
     */
    void deliver(Order order);

    /**
     * Cancel.
     *
     * @param order the order
     */
    void cancel(Order order);

    /**
     * Return order.
     *
     * @param order the order
     */
    void returnOrder(Order order);
}
