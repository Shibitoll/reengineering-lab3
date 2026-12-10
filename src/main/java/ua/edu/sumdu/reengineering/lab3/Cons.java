package ua.edu.sumdu.reengineering.lab3;

import java.util.Objects;

/**
 * Незмінюваний вузол непорожнього списку {@link FunList}, що зберігає голову та хвіст.
 */
public final class Cons extends FunList {

    private final int head;
    private final FunList tail;

    /**
     * Створює новий вузол списку із заданою головою та хвостом.
     *
     * @param head ціле значення голови вузла
     * @param tail хвіст списку; не {@code null}
     * @throws NullPointerException якщо {@code tail == null}
     */
    public Cons(int head, FunList tail) {
        this.head = head;
        this.tail = Objects.requireNonNull(tail, "tail must not be null");
    }

    /**
     * Створює одноелементний список із порожнім хвостом {@link Empty#instance()}.
     *
     * @param head ціле значення єдиного елемента списку
     */
    public Cons(int head) {
        this(head, Empty.instance());
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int head() {
        return head;
    }

    @Override
    public FunList tail() {
        return tail;
    }

    @Override
    public FunList append(FunList other) {
        Objects.requireNonNull(other, "other list must not be null");
        return new Cons(head, tail.append(other));
    }

    @Override
    public FunList insertInOrder(int value) {
        if (value <= head) {
            return new Cons(value, this);
        }
        return new Cons(head, tail.insertInOrder(value));
    }

    @Override
    public FunList sort() {
        return tail.sort().insertInOrder(head);
    }

    @Override
    protected void appendTo(StringBuilder builder) {
        builder.append(head);
        if (!tail.isEmpty()) {
            builder.append(' ');
            tail.appendTo(builder);
        }
    }
}