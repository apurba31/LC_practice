package com.dsa.practice.lld;

import java.util.ArrayList;
import java.util.List;

/**
 * Combines object ownership, shared references and polymorphism in an ordering system.
 * <h2>Relationship map</h2>
 * <ul>
 *   <li><b>Aggregation</b> &mdash; {@link Catalog} groups independently created {@link Product} objects.</li>
 *   <li><b>Dependency</b> &mdash; {@link Catalog#addTo} uses an {@link Order} only during the call.</li>
 *   <li><b>Composition</b> &mdash; {@link Order} creates and owns its {@link Order.Line} objects.</li>
 *   <li><b>Association</b> &mdash; {@link Order.Line} refers to a shared {@link Product}.</li>
 *   <li><b>Association</b> &mdash; {@link Order} retains a {@link Customer} for shipping calculations.</li>
 *   <li><b>Inheritance</b> &mdash; {@link RegularCustomer} and {@link PremiumCustomer} extend {@link Customer}.</li>
 * </ul>
 * <p>A {@link Catalog} aggregates products. An {@link Order} owns its lines and
 * references a customer whose runtime type determines shipping. Each line refers
 * to a shared product while retaining the unit price at the time of addition.
 * <p>Follow the book through {@link #main(String[])}. The first order keeps its
 * original price after a price change and delisting. A second catalog can still
 * sell the same book at the updated price. Amounts use whole currency units.
 */
public class ComplexRelationshipLab {
    /**
     * Represents one item shared across catalogs and order lines.
     * Catalog lookups distinguish instances even if their names match.
     */
    static class Product {
        /** Stable name displayed on receipts. */
        final String name;
        /** Current unit price used for new lines. */
        int price;

        /**
         * Creates a product independently of any catalog.
         * @param name receipt label
         * @param price initial unit price
         */
        Product(String name, int price) {
            this.name = name;
            this.price = price;
        }
    }

    /**
     * Aggregates products and checks availability before passing an item to an order.
     * Each catalog controls its own listings.
     */
    static class Catalog {

        /** <b>Aggregation (Catalog to Product).</b> Multiple catalogs can list the same product. */
        private final List<Product> products = new ArrayList<>();

        /**
         * Appends a listing without copying the product.
         * @param product shared product to offer
         */
        void list(Product product) {
            products.add(product);
        }

        /**
         * Removes the first matching listing if present. Existing order lines are unaffected.
         * @param product product instance to remove
         */
        void delist(Product product) {
            products.remove(product);
        }

        /**
         * <b>Dependency (Catalog to Order).</b> The catalog uses the supplied order without storing it.
         * After checking availability, it asks the order to create a line at the current price.
         * @param order destination draft
         * @param product listed product instance
         * @param quantity number of units to add
         * @throws IllegalArgumentException if the product is unavailable or a draft receives a nonpositive quantity
         * @throws IllegalStateException if the product is listed but the order was already submitted
         */
        void addTo(Order order, Product product, int quantity) {
            if (!products.contains(product)) {
                throw new IllegalArgumentException("Product is unavailable");
            }
            order.add(product, quantity);
        }
    }

    /** Defines the shipping policy an order consults when calculating its total. */
    static abstract class Customer {
        /**
         * Calculates the shipping charge for one order.
         * @return shipping fee in whole currency units
         */
        abstract int shippingFee();
    }

    /** <b>Inheritance.</b> RegularCustomer is a Customer that charges flat shipping. */
    static class RegularCustomer extends Customer {
        /**
         * Applies standard shipping.
         * @return 50 currency units
         */
        @Override
        int shippingFee() {
            return 50;
        }
    }

    /** <b>Inheritance.</b> PremiumCustomer is a Customer that provides free shipping. */
    static class PremiumCustomer extends Customer {
        /**
         * Waives the shipping charge.
         * @return zero
         */
        @Override
        int shippingFee() {
            return 0;
        }
    }

    /**
     * Owns the lines of a single purchase and associates them with a customer.
     * An order starts as an empty draft. Adding a product creates a fresh line,
     * even when another line references the same product. Submission closes the
     * order to further additions.
     */
    static class Order {

        /**
         * Captures one addition to the order. The product reference supplies the name,
         * while the copied price protects the calculation from subsequent price changes.
         */
        private static class Line {

            /** <b>Association (Line to Product).</b> The line keeps a reference to a shared product. */
            final Product product;
            /** Unit price copied when this line was created. */
            final int unitPrice;
            /** Number of units purchased at the captured price. */
            final int quantity;

            /**
             * Snapshots the current price for the requested units.
             * @param product product being purchased
             * @param quantity validated number of units
             */
            Line(Product product, int quantity) {
                this.product = product;
                this.unitPrice = product.price;
                this.quantity = quantity;
            }
        }

        /** <b>Composition (Order to Line).</b> Each line belongs exclusively to the order that created it. */
        private final List<Line> lines = new ArrayList<>();
        /** <b>Association (Order to Customer).</b> Several orders can refer to the same customer. */
        private final Customer customer;
        /** Whether the draft has been submitted. */
        private boolean submitted;

        /**
         * Creates an empty draft for a customer.
         * @param customer customer responsible for this purchase
         */
        Order(Customer customer) {
            this.customer = customer;
        }

        /**
         * Appends a line after checking the order state and quantity.
         * @param product product approved by the catalog
         * @param quantity units to purchase
         * @throws IllegalStateException if already submitted
         * @throws IllegalArgumentException if the draft receives a nonpositive quantity
         */
        private void add(Product product, int quantity) {
            if (submitted) {
                throw new IllegalStateException("Order already submitted");
            }
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            lines.add(new Line(product, quantity));
        }

        /**
         * Closes a nonempty draft to further additions.
         * @throws IllegalStateException if empty or previously submitted
         */
        void submit() {
            if (submitted || lines.isEmpty()) {
                throw new IllegalStateException("Expected a nonempty draft");
            }
            submitted = true;
        }

        /**
         * Sums each captured unit price times its quantity and adds shipping once.
         * The shipping policy also applies when querying an empty draft.
         * @return current order amount including shipping
         */
        int total() {
            int sum = customer.shippingFee();
            for (Line line : lines) {
                sum += line.unitPrice * line.quantity;
            }
            return sum;
        }

        /**
         * Prints the product name, quantity and captured price for each line, followed by
         * {@link #total()}. Printing a draft leaves it open for additions.
         */
        void printReceipt() {
            for (Line line : lines) {
                System.out.println(line.product.name + " x " + line.quantity + " at " + line.unitPrice);
            }
            System.out.println("Total including shipping = " + total());
        }
    }

    /**
     * Demonstrates repricing, independent catalog listings and submission rules.
     * @param args ignored
     * @throws AssertionError if totals differ from expectations or an invalid addition succeeds
     */
    public static void main(String[] args) {
        Product book = new Product("Java", 200);
        Catalog store = new Catalog();
        Catalog online = new Catalog();
        store.list(book);
        online.list(book);

        // Scenario 1. An existing order preserves the price captured at purchase.
        Order first = new Order(new RegularCustomer());
        store.addTo(first, book, 2);
        first.submit();
        book.price = 250;
        store.delist(book);
        first.printReceipt();

        // Scenario 2. Another catalog still sells the book at its new price.
        Order second = new Order(new PremiumCustomer());
        online.addTo(second, book, 2);
        second.submit();
        second.printReceipt();
        if (first.total() != 450 || second.total() != 500) {
            throw new AssertionError("Check price snapshots and shipping fees");
        }

        // Scenario 3. Catalog availability and order state are independent rules.
        try {
            store.addTo(new Order(new RegularCustomer()), book, 1);
            throw new AssertionError("Delisted product accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println(expected.getMessage());
        }
        try {
            online.addTo(first, book, 1);
            throw new AssertionError("Submitted order changed");
        } catch (IllegalStateException expected) {
            System.out.println(expected.getMessage());
        }
    }
}
