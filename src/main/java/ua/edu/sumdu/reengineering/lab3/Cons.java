package ua.edu.sumdu.reengineering.lab3;

import java.util.Objects;

/**
 * Незмінюваний вузол непорожнього списку {@link FunList}, що зберігає голову та хвіст.
 * <p>
 * Об'єкти цього класу є повністю незмінюваними (immutable). Усі операції
 * створюють та повертають нові екземпляри без зміни поточного об'єкта.
 * </p>
 */
public final class Cons extends FunList {

    private final int head;
    private final FunList tail;

    /**
     * Створює новий вузол списку із заданою головою та хвостом.
     *
     * @param head ціле значення голови вузла
     * @param tail хвіст списку; не повинно бути {@code null}
     * @throws NullPointerException якщо {@code tail == null}
     */
    public Cons(int head, FunList tail) {
        this.head = head;
        this.tail = Objects.requireNonNull(tail, "tail must not be null");
    }

    /**
     * Створює новий одноелементний список із заданим значенням голови
     * та порожнім хвостом {@link Empty#instance()}.
     *
     * @param head ціле значення єдиного елемента
     */
    public Cons(int head) {
        this(head, Empty.instance());
    }

    /**
     * {@inheritDoc}
     *
     * @return завжди {@code false} для непорожнього вузла
     */
    @Override
    public boolean isEmpty() {
        return false;
    }

    /**
     * {@inheritDoc}
     *
     * @return значення голови поточного вузла
     */
    @Override
    public int head() {
        return head;
    }

    /**
     * {@inheritDoc}
     *
     * @return хвіст списку
     */
    @Override
    public FunList tail() {
        return tail;
    }

    /**
     * {@inheritDoc}
     *
     * @param other список для додавання; не {@code null}
     * @return новий список, що є результатом конкатенації поточного списку та {@code other}; вхідні списки не змінюються
     * @throws NullPointerException якщо {@code other == null}
     */
    @Override
    public FunList append(FunList other) {
        Objects.requireNonNull(other, "other list must not be null");
        return new Cons(head, tail.append(other));
    }

    /**
     * {@inheritDoc}
     *
     * @param value ціле число для вставки
     * @return новий відсортований список із вставленим значенням; поточний список не змінюється
     */
    @Override
    public FunList insertInOrder(int value) {
        if (value <= head) {
            return new Cons(value, this);
        }
        return new Cons(head, tail.insertInOrder(value));
    }

    /**
     * {@inheritDoc}
     *
     * @return новий відсортований у неспадаючому порядку список; поточний список не змінюється
     */
    @Override
    public FunList sort() {
        return tail.sort().insertInOrder(head);
    }

    /**
     * Додає текстове представлення елементів поточного вузла до накопичувача {@code builder}.
     *
     * @param builder об'єкт {@link StringBuilder} для формування рядка
     */
    @Override
    protected void appendTo(StringBuilder builder) {
        builder.append(head);
        if (!tail.isEmpty()) {
            builder.append(' ');
            tail.appendTo(builder);
        }
    }
}
