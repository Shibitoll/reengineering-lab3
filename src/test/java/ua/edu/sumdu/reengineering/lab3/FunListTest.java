package ua.edu.sumdu.reengineering.lab3;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class FunListTest {

    @Test
    void emptyShouldBeSingleton() {
        assertSame(Empty.instance(), Empty.instance());
    }

    @Test
    void oneArgumentConstructorShouldUseEmptyTail() {
        FunList list = new Cons(5);
        assertEquals(5, list.head());
        assertSame(Empty.instance(), list.tail());
    }

    @Test
    void appendShouldPreserveSources() {
        FunList left = new Cons(1, new Cons(2));
        FunList right = new Cons(3);

        FunList result = left.append(right);

        assertEquals("(1 2 3)", result.toString());
        assertEquals("(1 2)", left.toString());
        assertEquals("(3)", right.toString());
    }

    @Test
    void appendShouldRejectNull() {
        FunList list = new Cons(1);
        assertThrows(NullPointerException.class, () -> list.append(null));
    }

    @Test
    void emptyHeadShouldThrow() {
        assertThrows(NoSuchElementException.class, () -> Empty.instance().head());
    }

    @Test
    void toStringShouldMatchRequiredFormat() {
        assertEquals("()", Empty.instance().toString());
        FunList list = new Cons(-2, new Cons(0, new Cons(7, new Cons(7))));
        assertEquals("(-2 0 7 7)", list.toString());
    }

    @Test
    void appendWithEmpty() {
        FunList list = new Cons(1, new Cons(2));
        FunList resultFromEmpty = Empty.instance().append(list);
        FunList resultToList = list.append(Empty.instance());

        assertEquals("(1 2)", resultFromEmpty.toString());
        assertEquals("(1 2)", resultToList.toString());
        assertSame(list, resultFromEmpty);
    }

    @Test
    void insertInOrderAtBeginning() {
        FunList list = new Cons(2, new Cons(4));
        FunList result = list.insertInOrder(1);
        assertEquals("(1 2 4)", result.toString());
    }

    @Test
    void insertInOrderInMiddleOrEnd() {
        FunList list = new Cons(2, new Cons(4));
        FunList resultMiddle = list.insertInOrder(3);
        FunList resultEnd = list.insertInOrder(5);

        assertEquals("(2 3 4)", resultMiddle.toString());
        assertEquals("(2 4 5)", resultEnd.toString());
    }

    @Test
    void sortWithDuplicateValues() {
        FunList list = new Cons(3, new Cons(1, new Cons(3, new Cons(2))));
        FunList sorted = list.sort();
        assertEquals("(1 2 3 3)", sorted.toString());
    }
}