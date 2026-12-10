package ua.edu.sumdu.reengineering.lab3;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Представлення порожнього незмінюваного списку {@link FunList}.
 * Реалізовано за патерном Singleton: існує лише один екземпляр, доступний через {@link #instance()}.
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

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public int head() {
        throw new NoSuchElementException("head() requires a non-empty list");
    }

    @Override
    public FunList tail() {
        throw new NoSuchElementException("tail() requires a non-empty list");
    }

    @Override
    public FunList append(FunList other) {
        return Objects.requireNonNull(other, "other list must not be null");
    }

    @Override
    public FunList insertInOrder(int value) {
        return new Cons(value);
    }

    @Override
    public FunList sort() {
        return this;
    }

    @Override
    protected void appendTo(StringBuilder builder) {
        // Порожній список не додає жодних символів
    }
}