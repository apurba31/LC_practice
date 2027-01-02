package com.dsa.practice.lld;

import com.dsa.practice.lld.ComplexRelationshipLab.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexRelationshipLabTest {
    private final Product book = new Product("Java", 200);
    private final Catalog store = new Catalog();
    private final Order order = new Order(new RegularCustomer());

    @BeforeEach
    void listBook() {
        store.list(book);
    }

    @Test
    void multipleLinesIncurOneShippingFee() {
        Product pen = new Product("Pen", 10);
        store.list(pen);
        store.addTo(order, book, 2);
        store.addTo(order, pen, 3);
        assertEquals(480, order.total());
    }

    @Test
    void premiumCustomersReceiveFreeShipping() {
        Order premium = new Order(new PremiumCustomer());
        store.addTo(premium, book, 1);
        assertEquals(200, premium.total());
    }

    @Test
    void eachLineKeepsThePriceAtTheTimeItWasAdded() {
        store.addTo(order, book, 1);
        book.price = 250;
        store.addTo(order, book, 2);
        assertEquals(750, order.total());
    }

    @Test
    void delistingPreservesExistingOrdersAndOtherCatalogs() {
        Catalog online = new Catalog();
        online.list(book);
        store.addTo(order, book, 1);
        order.submit();
        store.delist(book);
        Order next = new Order(new RegularCustomer());
        assertThrows(IllegalArgumentException.class, () -> store.addTo(next, book, 1));
        online.addTo(next, book, 2);
        assertEquals(450, next.total());
        assertEquals(250, order.total());
    }

    @Test
    void rejectedQuantitiesLeaveOrderEmpty() {
        assertThrows(IllegalArgumentException.class, () -> store.addTo(order, book, 0));
        assertThrows(IllegalArgumentException.class, () -> store.addTo(order, book, -1));
        assertThrows(IllegalStateException.class, order::submit);
    }

    @Test
    void submittedOrderRejectsChangesAndResubmission() {
        store.addTo(order, book, 1);
        order.submit();
        assertThrows(IllegalStateException.class, () -> store.addTo(order, book, 1));
        assertThrows(IllegalStateException.class, order::submit);
        assertEquals(250, order.total());
    }
}
