package ua.edu.sumdu.reengineering.lab3;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Представлення порожнього незмінюваного списку {@link FunList}.
 * <p>
 * Реалізовано за патерном Singleton: існує лише один екземпляр, доступний через {@link #instance()}.
 * Порожній список не містить елементів, тому операції {@link #head()} та {@link #tail()}
 * кидають виняток {@link NoSuchElementException}.
 * </p>
 */
public final class Empty extends FunList {

    private static final Empty INSTANCE = new Empty();

    private Empty() {
    }

    /**
     * Повертає єдиний екземпляр порожнього списку.
     *
     * @return єдиний екземпляр {@code Empty}
     */
    public static Empty instance() {
        return INSTANCE;
    }

    /**
     * {@inheritDoc}
     *
     * @return завжди {@code true}
     */
    @Override
    public boolean isEmpty() {
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * @throws java.util.NoSuchElementException завжди, оскільки порожній список не має голови
     */
    @Override
    public int head() {
        throw new NoSuchElementException("head() requires a non-empty list");
    }

    /**
     * {@inheritDoc}
     *
     * @throws java.util.NoSuchElementException завжди, оскільки порожній список не має хвоста
     */
    @Override
    public FunList tail() {
        throw new NoSuchElementException("tail() requires a non-empty list");
    }

    /**
     * {@inheritDoc}
     *
     * @param other список для додавання; не {@code null}
     * @return переданий список {@code other}
     * @throws NullPointerException якщо {@code other == null}
     */
    @Override
    public FunList append(FunList other) {
        return Objects.requireNonNull(other, "other list must not be null");
    }

    /**
     * {@inheritDoc}
     *
     * @param value ціле число для вставки
     * @return новий одноелементний список, що містить {@code value}
     */
    @Override
    public FunList insertInOrder(int value) {
        return new Cons(value);
    }

    /**
     * {@inheritDoc}
     *
     * @return поточний порожній список (оскільки він уже відсортований)
     */
    @Override
    public FunList sort() {
        return this;
    }

    /**
     * Порожній список не додає жодних символів до накопичувача {@code builder}.
     *
     * @param builder об'єкт {@link StringBuilder}
     */
    @Override
    protected void appendTo(StringBuilder builder) {
        // Порожній список не додає жодних символів
    }
}
