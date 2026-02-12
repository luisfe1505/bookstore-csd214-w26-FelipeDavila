package csd214.bookstore.pojos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IPhoneTest {


    @Test
    void testEquality() {

        Iphone phone1 = new Iphone("iPhone 13", 999.00, 5, "Black", 128);
        Iphone phone2 = new Iphone("iPhone 13", 999.00, 5, "Black", 128);
        Iphone phone3 = new Iphone("iPhone 13", 999.00, 5, "Black", 256);


        assertEquals(phone1, phone2, "Identical iPhones should be equal");
        assertNotEquals(phone1, phone3, "iPhones with different storage should not be equal");
    }


    @Test
    void testConstructor() {

        Iphone phone = new Iphone("iPhone 15", 1200.00, 10, "Titanium", 512);


        assertEquals("iPhone 15", phone.getName());
        assertEquals("Titanium", phone.getColor());
        assertEquals(512, phone.getStorage());
    }


    @Test
    void testSellItem() {
        Iphone phone = new Iphone("Old iPhone", 500.00, 2, "White", 64);
        phone.sellItem();
        assertEquals(1, phone.getCopies(), "Stock should decrease to 1");
    }
}