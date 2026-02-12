package csd214.bookstore.pojos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotebookTest {

    @Test
    void testEquality() {

        Notebook n1 = new Notebook("Hilroy", 3.00, 20, "Hilroy", 100);
        Notebook n2 = new Notebook("Hilroy", 3.00, 20, "Hilroy", 100);
        Notebook n3 = new Notebook("Hilroy", 3.00, 20, "Hilroy", 200);

        assertEquals(n1, n2, "Identical notebooks should be equal");
        assertNotEquals(n1, n3, "Notebooks with different page counts should not be equal");
    }


    @Test
    void testConstructor() {

        Notebook n = new Notebook("Five Star", 5.00, 15, "Mead", 150);


        assertEquals("Five Star", n.getName());
        assertEquals("Mead", n.getBrand());
        assertEquals(150, n.getPageCount());
    }


    @Test
    void testSellItem() {

        Notebook n = new Notebook("Basic", 2.00, 5, "NoName", 80);


        n.sellItem();


        assertEquals(4, n.getCopies(), "Stock should decrease to 4");
    }
}