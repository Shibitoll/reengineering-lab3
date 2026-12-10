package ua.edu.sumdu.reengineering.lab3;

/**
 * Незмінюваний функціональний список цілих чисел.
 * <p>
 * Список є або порожнім значенням {@link Empty}, або непорожнім вузлом {@link Cons},
 * що містить голову та хвіст. Усі операції не змінюють поточний об'єкт.
 * </p>
 *
 * @author Бондарєв Іван
 * @since 2026
 */
public abstract sealed class FunList permits Empty, Cons {

    /**
     * Захищений конструктор для дозволених підкласів.
     */
    protected FunList() {
    }

    /**
     * Перевіряє, чи є список порожнім.
     *
     * @return {@code true}, якщо список не містить елементів; {@code false} інакше
     */
    public abstract boolean isEmpty();

    /**
     * Повертає перший елемент (голову) непорожнього списку.
     *
     * @return значення першого елемента
     * @throws java.util.NoSuchElementException якщо список порожній
     */
    public abstract int head();

    /**
     * Повертає хвіст списку (усі елементи, крім першого).
     *
     * @return незмінюваний список без першого елемента
     * @throws java.util.NoSuchElementException якщо список порожній
     */
    public abstract FunList tail();

    /**
     * Повертає новий список, що містить елементи поточного списку,
     * після яких розташовані елементи {@code other}.
     *
     * @param other список, який потрібно додати; не {@code null}
     * @return новий об'єднаний список; вхідні списки не змінюються
     * @throws NullPointerException якщо {@code other == null}
     */
    public abstract FunList append(FunList other);

    /**
     * Повертає новий відсортований у неспадаючому порядку список,
     * утворений вставкою {@code value} у поточний уже відсортований список.
     *
     * @param value ціле число для вставки
     * @return новий відсортований список; поточний список не змінюється
     */
    public abstract FunList insertInOrder(int value);

    /**
     * Повертає новий список із тими самими елементами, відсортованими у неспадаючому порядку.
     *
     * @return новий відсортований список; поточний список не змінюється
     */
    public abstract FunList sort();

    /**
     * Додає текстове представлення елементів списку до накопичувача {@code builder}.
     *
     * @param builder об'єкт {@link StringBuilder} для формування рядка
     */
    protected abstract void appendTo(StringBuilder builder);

    /**
     * Повертає рядкове представлення списку у форматі {@code (1 2 3)} або {@code ()}.
     *
     * @return рядок із елементами списку в круглих дужках через один пробіл
     */
    @Override
    public final String toString() {
        StringBuilder builder = new StringBuilder("(");
        appendTo(builder);
        return builder.append(")").toString();
    }
}